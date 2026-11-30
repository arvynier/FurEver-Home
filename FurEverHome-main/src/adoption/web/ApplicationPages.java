package adoption.web;

import adoption.exception.AdoptionException;
import adoption.exception.AdoptionException.NotFoundException;
import adoption.exception.AdoptionException.ValidationException;
import adoption.model.AdoptionApplication;
import adoption.model.AdoptionAssessment;
import adoption.model.Animal;
import adoption.model.AnimalProfile;
import adoption.model.ApplicationForm;
import adoption.model.ApplicationReview;
import adoption.model.User;

import java.util.List;
import java.util.Map;

/* Feature 5 (apply) and Feature 6 (track and review applications). */
final class ApplicationPages {

    private final Services s;

    ApplicationPages(Services services) {
        this.s = services;
    }

    void register(WebApp app) {
        app.get("/apply", c -> applyForm(c, Map.of(), null));
        app.post("/apply", this::submit);
        app.get("/applications", this::list);
        app.get("/applications/view", this::viewMine);
        app.get("/applications/review", this::review);
        app.get("/applications/decide", this::confirmDecision);
        app.post("/applications/decide", this::decide);
    }

    // ------------------------------------------------------------ apply

    private void applyForm(Ctx c, Map<String, String> v, String error) throws Exception {
        int animalID = c.getInt("animal", -1);
        Animal a = s.animalService.getAnimal(animalID);
        StringBuilder b = new StringBuilder();
        b.append(View.animalCard(a, s.posterOf(a)));

        String blocked = null;
        if (a.isPostedBy(c.user().getID())) {
            blocked = "You cannot apply to adopt your own animal listing.";
        } else if (a.getStatus() != Animal.AdoptionStatus.AVAILABLE) {
            blocked = "This animal is not currently available for adoption.";
        }
        if (blocked != null) {
            b.append(View.notice(View.esc(blocked), true));
            c.html(View.page(c, "Apply", "Apply to adopt", "/animal?id=" + animalID, "browse", b.toString()));
            return;
        }

        try {
            AdoptionAssessment mine = s.assessments.getLatestAssessment(c.user());
            b.append("<div class=\"card pad\"><div class=\"cap\">Your readiness result</div><div class=\"row sb\"><b>")
                    .append(mine.getTotalScore()).append("/").append(AdoptionAssessment.MAX_SCORE).append("</b><span class=\"pill p-ok\">")
                    .append(View.esc(mine.getReadinessResult())).append("</span></div>")
                    .append("<div class=\"hint\">The poster will see this result with your application.</div></div>");
        } catch (NotFoundException | adoption.exception.NotFoundException e) {
            b.append(View.notice("You need to take the <a class=\"link\" href=\"/assessment\">readiness assessment</a> before you can apply.", true));
            c.html(View.page(c, "Apply", "Apply to adopt", "/animal?id=" + animalID, "browse", b.toString()));
            return;
        }

        if (error != null) {
            c.session.setFlash(error, true);
        }
        StringBuilder f = new StringBuilder();
        List<String[]> yesNo = List.of(new String[]{"yes", "Yes, I agree"}, new String[]{"no", "No"});
        f.append("<form method=\"post\" action=\"/apply\" class=\"fgrid\">").append(View.csrf(c))
                .append("<input type=\"hidden\" name=\"animal\" value=\"").append(animalID).append("\">")
                .append(View.textarea("reason", "Reason for adopting", View.val(v, "reason"), "Why do you want to adopt " + a.getName() + "?", true))
                .append(View.textarea("living", "Where will the animal live?", View.val(v, "living"), "Living arrangement: house or apartment, indoors or outdoors, fenced yard.", true))
                .append(View.input("caregiver", "Who will primarily take care of the animal?", "text", View.val(v, "caregiver"), null, true))
                .append(View.input("pets", "Existing pets", "text", View.val(v, "pets"), "Type None if you have no pets.", true))
                .append(View.choice("visit", "Do you agree to a home visit?", yesNo, View.val(v, "visit"), true))
                .append(View.textarea("message", "Message to the poster", View.val(v, "message"), null, false))
                .append(View.button("Submit application", "btn-p btn-w")).append("</form>");
        b = new StringBuilder("<div class=\"cols2\"><div class=\"col-stack\">" + b + "</div><div class=\"card pad20\">" + f + "</div></div>");
        c.html(View.page(c, "Apply", "Apply to adopt", "/animal?id=" + animalID, "browse", b.toString()));
    }

    private void submit(Ctx c) throws Exception {
        try {
            String visit = c.get("visit");
            if (!visit.equals("yes") && !visit.equals("no")) {
                throw new ValidationException("Please answer the home visit question.");
            }
            ApplicationForm form = new ApplicationForm(c.get("reason"), c.get("living"), c.get("caregiver"),
                    c.get("pets"), visit.equals("yes"), c.get("message"));
            AdoptionApplication saved = s.applications.submitApplication(c.user(), c.getInt("animal", -1), form);
            c.redirect("/applications/view?id=" + saved.getID(), "Application submitted successfully!");
        } catch (AdoptionException e) {
            applyForm(c, c.asValues(), e.getMessage());
        }
    }

    // ------------------------------------------------------------ lists

    private void list(Ctx c) throws Exception {
        boolean review = c.get("tab").equals("review");
        List<AdoptionApplication> mine = s.applications.getMyApplications(c.user());
        List<AdoptionApplication> forMe = s.applications.getApplicationsForMyAnimals(c.user());
        long waiting = forMe.stream().filter(a -> a.getStatus() == AdoptionApplication.Status.PENDING).count();

        StringBuilder b = new StringBuilder();
        b.append(View.seg(new String[][]{
                {"/applications?tab=mine", "My applications (" + mine.size() + ")", "mine"},
                {"/applications?tab=review", "For my animals (" + forMe.size() + ")", "review"}
        }, review ? "review" : "mine"));

        if (!review) {
            if (mine.isEmpty()) {
                b.append(View.notice("You have not applied for any animal yet. <a class=\"link\" href=\"/browse\">Browse animals</a>", false));
            }
            b.append("<div class=\"cards wide\">");
            for (AdoptionApplication a : reversed(mine)) {
                b.append(card("/applications/view?id=" + a.getID(), s.applications.getAnimalName(a.getAnimalID()),
                        "Application #" + a.getID(), a));
            }
            b.append("</div>");
        } else {
            if (waiting > 0) {
                b.append(View.notice("<b>" + waiting + "</b> application" + (waiting == 1 ? " is" : "s are") + " waiting for your decision.", false));
            }
            if (forMe.isEmpty()) {
                b.append(View.notice("No one has applied for your animals yet.", false));
            }
            b.append("<div class=\"cards wide\">");
            for (AdoptionApplication a : reversed(forMe)) {
                String who = s.users.findByID(a.getApplicantID()).map(User::getFullName).orElse("Unknown applicant");
                b.append(card("/applications/review?id=" + a.getID(), s.applications.getAnimalName(a.getAnimalID()),
                        "From " + who + " · #" + a.getID(), a));
            }
            b.append("</div>");
        }
        c.html(View.page(c, "Applications", "Applications", null, "apps", b.toString()));
    }

    private List<AdoptionApplication> reversed(List<AdoptionApplication> list) {
        List<AdoptionApplication> copy = new java.util.ArrayList<>(list);
        java.util.Collections.reverse(copy);
        return copy;
    }

    private String card(String href, String title, String subtitle, AdoptionApplication a) {
        return "<a class=\"card pad col g6\" href=\"" + href + "\"><div class=\"row sb g8\"><div class=\"h3\">" + View.esc(title)
                + "</div>" + View.appPill(a.getStatus()) + "</div><div class=\"sm\">" + View.esc(subtitle) + "</div>"
                + "<div class=\"row sb sm\"><span>Score " + a.getAssessmentScore() + "/" + AdoptionAssessment.MAX_SCORE + " · "
                + View.esc(a.getReadinessResult()) + "</span><span>" + View.esc(a.getSubmittedAtText()) + "</span></div></a>";
    }

    // ------------------------------------------------------------ applicant view

    private void viewMine(Ctx c) throws Exception {
        int id = c.getInt("id", -1);
        AdoptionApplication app = null;
        for (AdoptionApplication a : s.applications.getMyApplications(c.user())) {
            if (a.getID() == id) {
                app = a;
            }
        }
        if (app == null) {
            c.redirectError("/applications", "Adoption application was not found.");
            return;
        }

        ApplicationForm f = app.getForm();
        StringBuilder b = new StringBuilder();
        b.append("<div class=\"row sb g8\"><div><div class=\"h2\">").append(View.esc(s.applications.getAnimalName(app.getAnimalID())))
                .append("</div><div class=\"m\">Application #").append(app.getID()).append("</div></div>")
                .append(View.appPill(app.getStatus())).append("</div>");
        b.append("<div class=\"cols2\"><div class=\"col-stack\">");

        switch (app.getStatus()) {
            case PENDING -> b.append(View.notice("The poster has not decided yet. You can check back here for updates.", false));
            case REJECTED -> b.append(View.notice("The poster did not approve this application. You can still browse other animals.", true));
            case APPROVED -> {
                b.append(View.notice("Congratulations! Your application was approved. Please contact the poster to arrange the adoption.", false));
                try {
                    AnimalProfile p = s.browse.getProfile(app.getAnimalID());
                    b.append("<div class=\"card pad\"><div class=\"cap\" style=\"margin-bottom:6px\">Poster contact</div>")
                            .append(View.kv("Name", p.getPosterName())).append(View.kv("Mobile", p.getPosterMobile()))
                            .append(View.kv("Email", p.getPosterEmail())).append("</div>");
                } catch (AdoptionException e) {
                    // poster details are not available; the message above still applies
                }
            }
        }
        b.append("<div class=\"card pad\">").append(View.kv("Assessment score", app.getAssessmentScore() + "/" + AdoptionAssessment.MAX_SCORE))
                .append(View.kv("Readiness result", app.getReadinessResult())).append(View.kv("Date submitted", app.getSubmittedAtText())).append("</div>");
        b.append("</div><div class=\"col-stack\">");
        b.append(answers(f));
        b.append(View.link("/animal?id=" + app.getAnimalID(), "View animal", "btn-s"));
        b.append("</div></div>");
        c.html(View.page(c, "Application", "My application", "/applications", "apps", b.toString()));
    }

    private String answers(ApplicationForm f) {
        return "<div class=\"card pad\"><div class=\"cap\" style=\"margin-bottom:6px\">Application answers</div>"
                + View.kv("Reason for adopting", f.getReasonForAdopting())
                + View.kv("Living arrangement", f.getLivingArrangement())
                + View.kv("Primary caregiver", f.getPrimaryCaregiver())
                + View.kv("Existing pets", f.getExistingPets())
                + View.kv("Agrees to home visit", f.isHomeVisitAgreed() ? "Yes" : "No")
                + View.kv("Message to poster", f.getMessageToPoster()) + "</div>";
    }

    // ------------------------------------------------------------ poster review

    private void review(Ctx c) throws Exception {
        int id = c.getInt("id", -1);
        ApplicationReview r;
        try {
            r = s.applications.getReviewDetails(c.user(), id);
        } catch (AdoptionException e) {
            c.redirectError("/applications?tab=review", e.getMessage());
            return;
        }
        AdoptionApplication app = r.getApplication();
        User u = r.getApplicant();
        AdoptionAssessment as = r.getAssessment();

        StringBuilder b = new StringBuilder();
        b.append("<div class=\"row sb g8\"><div><div class=\"h2\">").append(View.esc(r.getAnimal().getName()))
                .append("</div><div class=\"m\">Application #").append(app.getID()).append("</div></div>")
                .append(View.appPill(app.getStatus())).append("</div>");

        b.append("<div class=\"cols2\"><div class=\"col-stack\">");
        b.append("<div class=\"card pad\">").append(View.kv("Application ID", String.valueOf(app.getID())))
                .append(View.kv("Animal ID", String.valueOf(app.getAnimalID())))
                .append(View.kv("Applicant ID", String.valueOf(app.getApplicantID())))
                .append(View.kv("Current status", app.getStatus().name()))
                .append(View.kv("Date submitted", app.getSubmittedAtText())).append("</div>");

        b.append("<div class=\"card pad\"><div class=\"row g12\" style=\"margin-bottom:6px\">").append(View.avatar(u, "sm"))
                .append("<div><div class=\"h4\">").append(View.esc(u.getFullName())).append("</div><div class=\"cap\">Applicant information</div></div></div>")
                .append(View.kv("Name", u.getFullName())).append(View.kv("Age", String.valueOf(u.getAge())))
                .append(View.kv("Mobile", u.getMobileNumber())).append(View.kv("Email", u.getEmail()))
                .append(View.kv("Address", u.getAddress())).append("</div>");

        b.append("</div><div class=\"col-stack\">");
        b.append("<div class=\"card pad20 col g12\"><div class=\"cap\">Readiness assessment</div><div class=\"row sb\"><div class=\"h2\">")
                .append(app.getAssessmentScore()).append("/").append(AdoptionAssessment.MAX_SCORE).append("</div><span class=\"pill p-ok\">")
                .append(View.esc(app.getReadinessResult())).append("</span></div>");
        if (as != null) {
            int max = AdoptionAssessment.MAX_CATEGORY_SCORE;
            b.append(AssessmentPages.score("Financial score", as.getFinancialScore(), max))
                    .append(AssessmentPages.score("Time score", as.getTimeScore(), max))
                    .append(AssessmentPages.score("Living environment score", as.getLivingEnvironmentScore(), max))
                    .append(AssessmentPages.score("Care experience score", as.getCareExperienceScore(), max));
        }
        b.append("</div>");
        b.append(answers(app.getForm()));
        b.append("</div></div>");

        if (app.getStatus() == AdoptionApplication.Status.PENDING) {
            b.append("<div class=\"btnrow\">")
                    .append(View.link("/applications/decide?id=" + app.getID() + "&decision=APPROVED", "Approve", "btn-p"))
                    .append(View.link("/applications/decide?id=" + app.getID() + "&decision=REJECTED", "Reject", "btn-ds"))
                    .append("</div>");
        } else {
            b.append(View.notice("This application was already " + app.getStatus().name().toLowerCase() + ".", false));
        }
        c.html(View.page(c, "Review application", "Review application", "/applications?tab=review", "apps", b.toString()));
    }

    private void confirmDecision(Ctx c) throws Exception {
        int id = c.getInt("id", -1);
        AdoptionApplication.Status decision = AnimalPages.enumOf(AdoptionApplication.Status.class, c.get("decision"));
        if (decision == null || decision == AdoptionApplication.Status.PENDING) {
            c.redirectError("/applications?tab=review", "Decision must be APPROVED or REJECTED.");
            return;
        }
        ApplicationReview r;
        try {
            r = s.applications.getReviewDetails(c.user(), id);
        } catch (AdoptionException e) {
            c.redirectError("/applications?tab=review", e.getMessage());
            return;
        }
        boolean approve = decision == AdoptionApplication.Status.APPROVED;
        String body = "<div class=\"confirm\"><h2 class=\"h2\">" + (approve ? "Approve" : "Reject") + " this application?</h2>"
                + "<p class=\"m\">" + View.esc(r.getApplicant().getFullName()) + " applied for " + View.esc(r.getAnimal().getName()) + ".</p>"
                + (approve ? "<p class=\"m\">" + View.esc(r.getAnimal().getName())
                + " will be marked as Pending and hidden from Browse.</p>" : "")
                + "<form class=\"stack\" method=\"post\" action=\"/applications/decide\">" + View.csrf(c)
                + "<input type=\"hidden\" name=\"id\" value=\"" + id + "\"><input type=\"hidden\" name=\"decision\" value=\"" + decision.name() + "\">"
                + View.button(approve ? "Yes, approve" : "Yes, reject", approve ? "btn-p btn-w" : "btn-d btn-w")
                + View.link("/applications/review?id=" + id, "Cancel", "btn-s btn-w") + "</form></div>";
        c.html(View.page(c, "Confirm", "Confirm decision", "/applications/review?id=" + id, "apps", body));
    }

    private void decide(Ctx c) throws Exception {
        int id = c.getInt("id", -1);
        try {
            AdoptionApplication.Status decision = AnimalPages.enumOf(AdoptionApplication.Status.class, c.get("decision"));
            s.applications.updateApplicationStatus(c.user(), id, decision);
            c.redirect("/applications/review?id=" + id, "Application status updated to " + decision + ".");
        } catch (AdoptionException e) {
            c.redirectError("/applications/review?id=" + id, e.getMessage());
        }
    }
}
