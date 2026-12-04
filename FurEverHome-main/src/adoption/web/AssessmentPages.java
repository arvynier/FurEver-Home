package adoption.web;

import adoption.exception.AdoptionException;
import adoption.exception.AdoptionException.NotFoundException;
import adoption.exception.AdoptionException.ValidationException;
import adoption.model.AdoptionAssessment;

/* Feature 4: Adoption Readiness Assessment (same questions as the console menu). */
final class AssessmentPages {

    private static final String[][] CATEGORIES = {
            {"Financial Capacity", "f"},
            {"Time Commitment", "t"},
            {"Living Environment", "l"},
            {"Care Experience", "c"}
    };

    private static final String[][] QUESTIONS = {
            {
                    "I can regularly afford food, supplies, and basic care for a pet.",
                    "I can handle expected veterinary and other pet-related expenses.",
                    "I have savings or a plan to cover unexpected emergency vet costs.",
                    "I have a stable income or support to cover a pet's costs for its whole life.",
                    "I have considered recurring costs such as vaccinations, grooming, and preventive treatments."
            },
            {
                    "I have enough time every day to properly care for a pet.",
                    "I can provide regular attention, exercise, and companionship.",
                    "My daily schedule allows me to feed and clean up after a pet at consistent times.",
                    "I have someone or something arranged to care for a pet when I am away or in an emergency.",
                    "I am prepared to commit to a pet for its entire life, which may be many years."
            },
            {
                    "My home is safe and suitable for keeping a pet.",
                    "The people I live with are aware of and supportive of having a pet.",
                    "My home has enough space for a pet to move, rest, and play comfortably.",
                    "I am allowed to keep a pet where I live (landlord, building, or community rules).",
                    "I can keep hazards such as toxic items, exposed wires, and unsecured exits away from a pet."
            },
            {
                    "I understand the basic responsibilities involved in caring for a pet.",
                    "I am willing to learn more about proper pet care when necessary.",
                    "I have cared for a pet before, or I am comfortable seeking guidance from experienced owners or vets.",
                    "I know a pet's basic needs, such as proper diet, vaccinations, and regular vet checkups.",
                    "I am prepared to patiently handle training and behavioral challenges."
            }
    };

    private static final String[] SCALE = {"Strongly disagree", "Disagree", "Neutral", "Agree", "Strongly agree"};

    private final Services s;

    AssessmentPages(Services services) {
        this.s = services;
    }

    void register(WebApp app) {
        app.get("/assessment", this::show);
        app.post("/assessment", this::submit);
    }

    private AdoptionAssessment latest(Ctx c) throws AdoptionException {
        try {
            return s.assessments.getLatestAssessment(c.user());
        } catch (NotFoundException | adoption.exception.NotFoundException e) {
            return null;
        }
    }

    private void show(Ctx c) throws Exception {
        AdoptionAssessment latest = latest(c);
        boolean retake = c.has("retake");
        StringBuilder b = new StringBuilder();

        if (latest != null) {
            b.append(result(latest));
            if (!retake) {
                b.append("<div class=\"btnrow\">").append(View.link("/assessment?retake=1", "Retake the assessment", "btn-s"))
                        .append(View.link("/browse", "Browse animals", "btn-p")).append("</div>");
                c.html(View.page(c, "Readiness assessment", "Readiness assessment", null, "assessment", b.toString()));
                return;
            }
        }
        b.append(form(c));
        c.html(View.page(c, "Readiness assessment", "Readiness assessment", null, "assessment", b.toString()));
    }

    /* Scores of the four categories, the total and the readiness result. */
    static String result(AdoptionAssessment a) {
        int max = AdoptionAssessment.MAX_CATEGORY_SCORE;
        int pct = AdoptionAssessment.MAX_SCORE <= 0 ? 0 : a.getTotalScore() * 100 / AdoptionAssessment.MAX_SCORE;
        StringBuilder b = new StringBuilder("<div class=\"card pad20 col g16\"><div class=\"cap\">Your latest result</div><div class=\"resultcard\">");
        b.append("<div class=\"ring\" style=\"--p:").append(pct).append("\"><i><b>").append(a.getTotalScore()).append("</b><span>/")
                .append(AdoptionAssessment.MAX_SCORE).append("</span></i></div><div class=\"bars\">");
        b.append("<div class=\"row g12 wrap\"><div class=\"h1\">").append(a.getTotalScore()).append("/").append(AdoptionAssessment.MAX_SCORE)
                .append("</div><span class=\"pill p-ok\">").append(View.esc(a.getReadinessResult())).append("</span></div>");
        b.append(score("Financial Capacity", a.getFinancialScore(), max));
        b.append(score("Time Commitment", a.getTimeScore(), max));
        b.append(score("Living Environment", a.getLivingEnvironmentScore(), max));
        b.append(score("Care Experience", a.getCareExperienceScore(), max));
        b.append("<div class=\"sm\">").append(String.format("%.1f", a.getPercentage())).append("% overall</div></div></div></div>");
        return b.toString();
    }

    static String score(String label, int value, int max) {
        return "<div class=\"scorerow\"><div class=\"top\"><span>" + View.esc(label) + "</span><b>" + value + "/" + max + "</b></div>"
                + View.bar(value, max) + "</div>";
    }

    private String form(Ctx c) {
        StringBuilder b = new StringBuilder();
        b.append("<div class=\"notice\"><span>Rate each statement from 1 to 5. ")
                .append("1 = Strongly disagree, 3 = Neutral, 5 = Strongly agree.</span></div>");
        b.append("<form method=\"post\" action=\"/assessment\" class=\"col g16\">").append(View.csrf(c));
        for (int cat = 0; cat < CATEGORIES.length; cat++) {
            b.append("<div class=\"card qcard\"><div class=\"qh\"><span class=\"qn\">").append(cat + 1).append("</span><h2>")
                    .append(View.esc(CATEGORIES[cat][0])).append("</h2></div><div class=\"qb\">");
            for (int q = 0; q < QUESTIONS[cat].length; q++) {
                String name = "q_" + CATEGORIES[cat][1] + (q + 1);
                b.append("<div class=\"q\"><div class=\"qt\">").append(q + 1).append(". ").append(View.esc(QUESTIONS[cat][q])).append("</div><div class=\"scale\">");
                for (int n = 1; n <= 5; n++) {
                    b.append("<label class=\"rc\" title=\"").append(SCALE[n - 1]).append("\"><input type=\"radio\" name=\"").append(name)
                            .append("\" value=\"").append(n).append("\"").append(n == 1 ? " required" : "").append(">").append(n).append("</label>");
                }
                b.append("</div><div class=\"legend\"><span>Strongly disagree</span><span>Neutral</span><span>Strongly agree</span></div></div>");
            }
            b.append("</div></div>");
        }
        b.append(View.button("See my result", "btn-p btn-w")).append("</form>");
        return b.toString();
    }

    private void submit(Ctx c) throws Exception {
        try {
            int[] totals = new int[4];
            for (int cat = 0; cat < 4; cat++) {
                for (int q = 1; q <= 5; q++) {
                    int answer = c.getInt("q_" + CATEGORIES[cat][1] + q, 0);
                    if (answer < 1 || answer > 5) {
                        throw new ValidationException("Please answer every question with a number from 1 to 5.");
                    }
                    totals[cat] += answer;
                }
            }
            AdoptionAssessment done = s.assessments.takeAssessment(c.user(), totals[0], totals[1], totals[2], totals[3]);
            c.redirect("/assessment", "Assessment saved: " + done.getReadinessResult() + ".");
        } catch (AdoptionException e) {
            c.redirectError("/assessment?retake=1", e.getMessage());
        }
    }
}
