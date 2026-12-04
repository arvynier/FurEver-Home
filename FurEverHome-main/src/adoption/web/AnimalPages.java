package adoption.web;

import adoption.exception.AdoptionException;
import adoption.exception.AdoptionException.ValidationException;
import adoption.model.Animal;
import adoption.model.Animal.AdoptionStatus;
import adoption.model.Animal.AnimalType;
import adoption.model.Animal.ListingType;
import adoption.model.Animal.Sex;
import adoption.model.Animal.VaccinationStatus;
import adoption.model.AnimalDetails;
import adoption.model.AnimalFilter;
import adoption.model.AnimalProfile;
import adoption.model.User;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* Feature 2 (browse and profiles) and Feature 3 (listing management). */
final class AnimalPages {

    private final Services s;

    AnimalPages(Services services) {
        this.s = services;
    }

    void register(WebApp app) {
        app.get("/browse", this::browse);
        app.get("/animal", this::animal);
        app.get("/listings", this::myListings);
        app.get("/listings/new", c -> c.html(listingForm(c, null, Map.of(), null)));
        app.post("/listings/new", this::create);
        app.get("/listings/edit", this::editForm);
        app.post("/listings/edit", this::saveEdit);
        app.post("/listings/status", this::changeStatus);
        app.get("/listings/delete", this::confirmDelete);
        app.post("/listings/delete", this::delete);
    }

    static <E extends Enum<E>> E enumOf(Class<E> type, String text) {
        try {
            return text == null || text.isBlank() ? null : Enum.valueOf(type, text.trim());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    // ------------------------------------------------------------ browse

    private void browse(Ctx c) throws Exception {
        AnimalFilter filter = new AnimalFilter();
        filter.setType(enumOf(AnimalType.class, c.get("type")));
        filter.setListingType(enumOf(ListingType.class, c.get("listing")));
        filter.setKeyword(c.get("q"));
        filter.setVaccinatedOnly(c.checked("vacc"));
        filter.setSpayedNeuteredOnly(c.checked("spay"));

        List<Animal> animals = s.browse.browse(filter);
        boolean filtered = !filter.toString().startsWith("None");

        List<String[]> types = new ArrayList<>();
        types.add(new String[]{"", "Any"});
        types.addAll(View.enumOptions(AnimalType.values()));
        List<String[]> listings = new ArrayList<>();
        listings.add(new String[]{"", "Any"});
        listings.addAll(View.enumOptions(ListingType.values()));

        StringBuilder b = new StringBuilder();
        b.append("<div class=\"browse\"><form class=\"card side\" method=\"get\" action=\"/browse\" data-live-filter><h2>Search and filter</h2>")
                .append(View.input("q", "Name, breed or location", "text", c.get("q"), null, false))
                .append(View.choice("type", "Animal", types, c.get("type"), false))
                .append(View.choice("listing", "Listing", listings, c.get("listing"), false))
                .append(View.checkbox("vacc", "Fully vaccinated only", filter.isVaccinatedOnly()))
                .append(View.checkbox("spay", "Spayed or neutered only", filter.isSpayedNeuteredOnly()))
                .append("<div class=\"btnrow\">").append(View.button("Apply filters", "btn-p btn-sm"))
                .append("<a class=\"btn btn-s btn-sm\" href=\"/browse\" data-clear>Clear</a></div></form>");

        b.append("<div class=\"results\"><div class=\"resulthead\"><b data-count data-noun=\"animal\">").append(animals.size())
                .append(animals.size() == 1 ? " animal" : " animals").append(" available").append(filtered ? " (filtered)" : "")
                .append("</b><a class=\"btn btn-s btn-sm\" href=\"/listings/new\">Post an animal</a></div>");
        List<String> found = new ArrayList<>();
        for (Animal a : animals) {
            found.add(View.animalCard(a, s.posterOf(a)));
        }
        b.append(View.cards(found).replace("<div class=\"cards\">", "<div class=\"cards\" data-card-list>"));
        b.append("<div").append(animals.isEmpty() ? "" : " hidden").append(" data-empty>")
                .append(View.empty(View.ICON_SEARCH, "No animals match your search", "Try a different name or breed, or clear the filters.",
                        "<a class=\"btn btn-s btn-sm\" href=\"/browse\" data-clear>Clear filters</a>")).append("</div>");
        b.append("</div></div>");
        c.html(View.page(c, "Browse", "Browse animals", null, "browse", b.toString()));
    }

    // ------------------------------------------------------------ animal profile

    private void animal(Ctx c) throws Exception {
        int id = c.getInt("id", -1);
        AnimalProfile profile = s.browse.getProfile(id);
        Animal a = profile.getAnimal();
        User me = c.user();
        boolean mine = a.isPostedBy(me.getID());

        StringBuilder b = new StringBuilder("<div class=\"detail\"><div class=\"gallery\">");
        List<String> photos = a.getPhotos();
        if (photos.isEmpty()) {
            b.append("<div class=\"ph-ph bigph\">").append(View.icon(View.ICON_PAW)).append("</div>");
        }
        StringBuilder viewer = new StringBuilder();
        if (!photos.isEmpty()) {
            // Each photo has an overlay (id=photo-N) shown by :target, so the viewer works without JavaScript. photo-viewer.js upgrades it (Esc, arrows).
            b.append("<div class=\"heroimg\" id=\"gallery\"><a class=\"zoom\" href=\"#photo-0\" aria-label=\"Open larger photo\"><img class=\"cover\" src=\"")
                    .append(View.esc(View.photoUrl(photos.get(0)))).append("\" alt=\"").append(View.esc(a.getType())).append(" named ")
                    .append(View.esc(a.getName())).append("\"><span class=\"zoomhint\">Click to enlarge</span></a></div>");
            if (photos.size() > 1) {
                b.append("<div class=\"thumbs\">");
                for (int i = 0; i < photos.size(); i++) {
                    b.append("<a href=\"#photo-").append(i).append("\" aria-label=\"Open photo ").append(i + 1).append("\"><img src=\"")
                            .append(View.esc(View.photoUrl(photos.get(i)))).append("\" alt=\"Photo ").append(i + 1).append(" of ")
                            .append(View.esc(a.getName())).append("\"></a>");
                }
                b.append("</div>");
            }
            for (int i = 0; i < photos.size(); i++) {
                viewer.append("<div class=\"lb\" id=\"photo-").append(i).append("\" role=\"dialog\" aria-label=\"Photo ").append(i + 1)
                        .append(" of ").append(photos.size()).append("\"><a class=\"lb-bg\" href=\"#gallery\" aria-label=\"Close photo\"></a>")
                        .append("<img src=\"").append(View.esc(View.photoUrl(photos.get(i)))).append("\" alt=\"Photo ").append(i + 1).append(" of ")
                        .append(View.esc(a.getName())).append("\">")
                        .append("<a class=\"lb-x\" href=\"#gallery\" aria-label=\"Close photo\" title=\"Close\">&#10005;<span>Close</span></a>");
                if (photos.size() > 1) {
                    int prev = (i + photos.size() - 1) % photos.size();
                    int next = (i + 1) % photos.size();
                    viewer.append("<a class=\"lb-nav lb-prev\" href=\"#photo-").append(prev).append("\" aria-label=\"Previous photo\">&#8249;</a>")
                            .append("<a class=\"lb-nav lb-next\" href=\"#photo-").append(next).append("\" aria-label=\"Next photo\">&#8250;</a>")
                            .append("<span class=\"lb-count\">").append(i + 1).append(" / ").append(photos.size()).append("</span>");
                }
                viewer.append("</div>");
            }
        }
        b.append("</div><div class=\"apanel\">");
        b.append("<div class=\"row sb g8\"><div><div class=\"h1\">").append(View.esc(a.getName())).append("</div>")
                .append("<div class=\"m\">").append(View.esc(a.getType())).append(" · ").append(View.esc(a.getBreed()))
                .append("</div></div>").append(View.statusPill(a.getStatus())).append("</div>");
        b.append("<div class=\"row g6 wrap\"><span class=\"tag\">").append(View.esc(a.getAgeDisplay())).append("</span><span class=\"tag\">")
                .append(View.esc(a.getSex())).append("</span><span class=\"tag\">").append(View.esc(a.getSizeCategory()))
                .append("</span><span class=\"tag ").append(a.getListingType() == ListingType.ADOPTION ? "t-ad" : "t-re").append("\">")
                .append(View.esc(a.getListingType())).append("</span></div>");

        b.append("<div class=\"facts\">")
                .append(fact("Location", a.getLocation()))
                .append(fact("Weight", a.getWeight() + " kg (" + a.getSizeCategory() + ")"))
                .append(fact("Vaccination", a.getVaccinationStatus().toString()))
                .append(fact("Spayed / neutered", a.isSpayedNeutered() ? "Yes" : "No"))
                .append("</div>");

        b.append("<div class=\"card pad poster\"><div class=\"cap\" style=\"margin-bottom:8px\">Posted by</div>")
                .append("<a class=\"posterlink\" href=\"/user?id=").append(profile.getPosterID()).append("\">")
                .append(View.avatarOf(profile.getPosterPicturePath(), profile.getPosterInitials(), "md"))
                .append("<span><b>").append(View.esc(profile.getPosterName())).append("</b><small>View public profile</small></span></a>")
                .append(View.kv("Mobile", profile.getPosterMobile()))
                .append(View.kv("Email", profile.getPosterEmail())).append("</div>");

        b.append("<div class=\"btnrow\">");
        if (mine) {
            b.append(View.link("/listings/edit?id=" + a.getID(), "Edit listing", "btn-s"))
                    .append("<a class=\"btn btn-ds\" href=\"/listings/delete?id=" + a.getID() + "\" data-confirm=\"Remove this listing and its photos? This cannot be undone.\" data-post=\"/listings/delete\" data-fields=\"id=" + a.getID() + "\">Remove</a>");
            b.append("</div><form class=\"card pad col g12\" method=\"post\" action=\"/listings/status\">").append(View.csrf(c))
                    .append("<input type=\"hidden\" name=\"id\" value=\"").append(a.getID()).append("\">")
                    .append(View.choice("status", "Adoption status", View.enumOptions(AdoptionStatus.values()), a.getStatus().name(), true))
                    .append(View.button("Update status", "btn-p btn-sm")).append("</form>");
        } else {
            if (a.getStatus() == AdoptionStatus.AVAILABLE) {
                b.append(View.link("/apply?animal=" + a.getID(), "Apply to adopt", "btn-p"));
            } else {
                b.append("<span class=\"btn btn-off\">Not available right now</span>");
            }
            b.append(View.link("/guide?type=" + a.getType().name(), "Care guide for " + a.getType(), "btn-s")).append("</div>");
        }
        b.append("</div></div>");
        b.append("<div class=\"about\">")
                .append(about("Appearance", a.getAppearance()))
                .append(about("Health condition", a.getHealthCondition()))
                .append(about("Personality", a.getPersonality()))
                .append(about("Care requirements", a.getCareRequirements()))
                .append("</div>").append(viewer);
        c.html(View.page(c, a.getName(), "Animal profile", mine ? "/listings" : "/browse", mine ? "listings" : "browse", b.toString()));
    }

    private static String fact(String label, String value) {
        return "<div class=\"fact\"><span>" + View.esc(label) + "</span><b>" + View.esc(value) + "</b></div>";
    }

    private static String about(String title, String text) {
        return "<div class=\"card aboutcard\"><h3>" + View.esc(title) + "</h3><p>" + View.esc(text) + "</p></div>";
    }

    // ------------------------------------------------------------ my listings

    private void myListings(Ctx c) throws Exception {
        List<Animal> mine = s.animalService.getListingsOf(c.user());
        StringBuilder b = new StringBuilder();
        long available = mine.stream().filter(x -> x.getStatus() == AdoptionStatus.AVAILABLE).count();
        long pending = mine.stream().filter(x -> x.getStatus() == AdoptionStatus.PENDING).count();
        long adopted = mine.stream().filter(x -> x.getStatus() == AdoptionStatus.ADOPTED).count();
        b.append("<div class=\"toolbar\"><div class=\"btnrow\">").append(View.link("/listings/new", "+ Post an animal", "btn-p btn-sm"))
                .append(View.link("/applications?tab=review", "Review applications", "btn-s btn-sm")).append("</div></div>");
        b.append("<div class=\"statbar\"><div class=\"stat\"><b>").append(available).append("</b><span>Available</span></div>")
                .append("<div class=\"stat\"><b>").append(pending).append("</b><span>Pending</span></div>")
                .append("<div class=\"stat\"><b>").append(adopted).append("</b><span>Adopted</span></div></div>");
        if (mine.isEmpty()) {
            b.append(View.empty(View.ICON_PAW, "You have not posted any animals yet",
                    "Post a dog or cat that needs a new home, and adopters will be able to find it.",
                    View.link("/listings/new", "Post an animal", "btn-p")));
        } else {
            List<String[]> types = new ArrayList<>();
            types.add(new String[]{"", "Any"});
            types.addAll(View.enumOptions(AnimalType.values()));
            List<String[]> statuses = new ArrayList<>();
            statuses.add(new String[]{"", "All statuses"});
            statuses.addAll(View.enumOptions(AdoptionStatus.values()));
            StringBuilder opts = new StringBuilder();
            for (String[] st : statuses) {
                opts.append("<option value=\"").append(View.esc(st[0])).append("\">").append(View.esc(st[1])).append("</option>");
            }
            b.append("<form class=\"card listfilter\" data-live-filter>")
                    .append(View.input("q", "Search my listings", "text", "", null, false))
                    .append(View.choice("type", "Animal", types, "", false))
                    .append("<div class=\"field\"><label class=\"lbl\" for=\"status\">Status</label><select class=\"input\" id=\"status\" name=\"status\">")
                    .append(opts).append("</select></div>")
                    .append("<a class=\"btn btn-s btn-sm\" href=\"/listings\" data-clear>Reset</a></form>");
        }
        List<String> mineCards = new ArrayList<>();
        for (Animal a : mine) {
            mineCards.add(View.animalCard(a));
        }
        if (!mine.isEmpty()) {
            b.append("<div class=\"sm\" data-count data-noun=\"listing\">").append(mine.size()).append(" listings</div>")
                    .append(View.cards(mineCards).replace("<div class=\"cards\">", "<div class=\"cards\" data-card-list>"))
                    .append("<div hidden data-empty>").append(View.empty(View.ICON_SEARCH, "No listings match",
                            "Try another search or reset the filters.", null)).append("</div>");
        }
        c.html(View.page(c, "My listings", "My listings", null, "listings", b.toString()));
    }

    // ------------------------------------------------------------ listing form

    private Map<String, String> valuesOf(AnimalDetails d) {
        Map<String, String> v = new HashMap<>();
        v.put("type", d.getType().name());
        v.put("name", d.getName());
        v.put("breed", d.getBreed());
        v.put("years", String.valueOf(d.getAgeMonths() / 12));
        v.put("months", String.valueOf(d.getAgeMonths() % 12));
        v.put("sex", d.getSex().name());
        v.put("weight", String.valueOf(d.getWeight()));
        v.put("appearance", d.getAppearance());
        v.put("health", d.getHealthCondition());
        v.put("vacc", d.getVaccinationStatus().name());
        v.put("spayed", d.isSpayedNeutered() ? "true" : "false");
        v.put("personality", d.getPersonality());
        v.put("care", d.getCareRequirements());
        v.put("location", d.getLocation());
        v.put("listing", d.getListingType().name());
        return v;
    }

    private String listingForm(Ctx c, Animal editing, Map<String, String> v, String error) {
        boolean edit = editing != null;
        if (v.isEmpty() && edit) {
            v = valuesOf(editing.toDetails());
        }
        StringBuilder b = new StringBuilder();
        b.append("<div class=\"postlayout\"><aside class=\"tips\"><h2>").append(edit ? "Update your listing" : "A good listing helps").append("</h2>")
                .append("<p>Clear details and photos help the right adopter find this animal.</p><ul>")
                .append("<li><b>1</b><span>Use real, recent photos in good light.</span></li>")
                .append("<li><b>2</b><span>Be honest about health, vaccines and personality.</span></li>")
                .append("<li><b>3</b><span>Say what care the animal needs every day.</span></li>")
                .append("<li><b>4</b><span>You review every application yourself.</span></li></ul>")
                .append("<div class=\"tipfoot\">Dogs and cats only. Adopters take a readiness assessment before they apply.</div></aside>")
                .append("<form method=\"post\" action=\"").append(edit ? "/listings/edit" : "/listings/new")
                .append("\" enctype=\"multipart/form-data\" class=\"card formcard\" data-validate>").append(View.csrf(c));
        if (edit) {
            b.append("<input type=\"hidden\" name=\"id\" value=\"").append(editing.getID()).append("\">");
        }
        b.append("<section class=\"fsec\"><div class=\"fhead\"><span class=\"fnum\">1</span><h3>Basic details</h3><p>Who is the animal, and is it for adoption or rehoming?</p></div><div class=\"fbody\">")
                .append(View.choice("type", "Animal type", View.enumOptions(AnimalType.values()), View.val(v, "type"), true))
                .append(View.input("name", "Name", "text", View.val(v, "name"), null, true))
                .append(View.input("breed", "Breed", "text", View.val(v, "breed"), "Example: Puspin, Aspin, Shih Tzu", true))
                .append("<div class=\"grid2\">").append(View.input("years", "Age (years)", "number", View.val(v, "years"), null, true))
                .append(View.input("months", "Age (months)", "number", View.val(v, "months"), null, true)).append("</div>")
                .append(View.choice("sex", "Sex", View.enumOptions(Sex.values()), View.val(v, "sex"), true))
                .append(View.input("weight", "Weight (kg)", "number", View.val(v, "weight"), null, true))
                .append(View.choice("listing", "Adoption or rehoming", View.enumOptions(ListingType.values()), View.val(v, "listing"), true))
                .append("</div></section>");
        b.append("<section class=\"fsec\"><div class=\"fhead\"><span class=\"fnum\">2</span><h3>Appearance and health</h3><p>Help adopters picture the animal and understand its health.</p></div><div class=\"fbody\">")
                .append(View.textarea("appearance", "Appearance", View.val(v, "appearance"), "Color, coat, markings.", true))
                .append(View.textarea("health", "Health condition", View.val(v, "health"), null, true))
                .append(View.choice("vacc", "Vaccination status", View.enumOptions(VaccinationStatus.values()), View.val(v, "vacc"), true))
                .append(View.checkbox("spayed", "Spayed or neutered", "true".equals(View.val(v, "spayed"))))
                .append("</div></section>");
        b.append("<section class=\"fsec\"><div class=\"fhead\"><span class=\"fnum\">3</span><h3>Personality and care</h3><p>Describe the temperament and what the animal needs every day.</p></div><div class=\"fbody\">")
                .append(View.textarea("personality", "Personality", View.val(v, "personality"), null, true))
                .append(View.textarea("care", "Care requirements", View.val(v, "care"), "Food, grooming, medicine, space.", true))
                .append("</div></section>");
        b.append("<section class=\"fsec\"><div class=\"fhead\"><span class=\"fnum\">4</span><h3>Location and photos</h3><p>Where the animal is, and clear photos of it.</p></div><div class=\"fbody\">")
                .append(View.input("location", "Location", "text", View.val(v, "location"), "Barangay, city", true));
        b.append("<div class=\"field\"><label class=\"lbl\" for=\"photos\">Photos")
                .append(edit ? " <span class=\"m\" style=\"font-weight:400\">(optional)</span>" : "")
                .append("</label><input class=\"input\" id=\"photos\" name=\"photos\" type=\"file\" multiple accept=\".jpg,.jpeg,.png\"")
                .append(edit ? "" : " required").append(" data-preview=\"photoprev\" data-max-files=\"7\"><div class=\"hint\">")
                .append(edit ? "Choose new photos only if you want to replace the current ones. " : "")
                .append("Up to 7 photos, JPG or PNG, 50 MB each.</div><div class=\"fv-msg\" id=\"photoprev-msg\" hidden></div>")
                .append("<div class=\"prevbox\" id=\"photoprev\"></div></div></div></section>");
        b.append("<div class=\"formfoot\">").append(View.button(edit ? "Save changes" : "Post animal", "btn-p"))
                .append(View.link(edit ? "/animal?id=" + editing.getID() : "/listings", "Cancel", "btn-s")).append("</div></form></div>");

        if (error != null) {
            c.session.setFlash(error, true);
        }
        return View.page(c, edit ? "Edit listing" : "Post an animal",
                edit ? "Edit listing" : "Post an animal", edit ? "/animal?id=" + editing.getID() : "/listings", "post", b.toString());
    }

    private AnimalDetails readDetails(Ctx c) throws ValidationException {
        AnimalDetails d = new AnimalDetails();
        d.setType(enumOf(AnimalType.class, c.get("type")));
        d.setName(c.get("name"));
        d.setBreed(c.get("breed"));
        int years = c.get("years").isBlank() ? 0 : AuthPages.parseNumber(c.get("years"));
        int months = c.get("months").isBlank() ? 0 : AuthPages.parseNumber(c.get("months"));
        if (years < 0 || months < 0) {
            throw new ValidationException("Please enter a valid number.");
        }
        d.setAgeMonths(years * 12 + months);
        d.setSex(enumOf(Sex.class, c.get("sex")));
        try {
            d.setWeight(c.get("weight").isBlank() ? 0 : Double.parseDouble(c.get("weight")));
        } catch (NumberFormatException e) {
            throw new ValidationException("Please enter a valid number.");
        }
        d.setAppearance(c.get("appearance"));
        d.setHealthCondition(c.get("health"));
        d.setVaccinationStatus(enumOf(VaccinationStatus.class, c.get("vacc")));
        d.setSpayedNeutered(c.checked("spayed"));
        d.setPersonality(c.get("personality"));
        d.setCareRequirements(c.get("care"));
        d.setLocation(c.get("location"));
        d.setListingType(enumOf(ListingType.class, c.get("listing")));
        return d;
    }

    private void create(Ctx c) throws Exception {
        List<Path> temps = new ArrayList<>();
        try {
            AnimalDetails details = readDetails(c);
            temps = Uploads.toTemp(c.filesOf("photos"));
            details.setPhotos(Uploads.paths(temps));
            Animal saved = s.animalService.postAnimal(c.user(), details);
            c.redirect("/animal?id=" + saved.getID(), "Your animal was posted.");
        } catch (AdoptionException e) {
            c.html(listingForm(c, null, c.asValues(), e.getMessage()));
        } finally {
            Uploads.delete(temps);
        }
    }

    private void editForm(Ctx c) throws Exception {
        Animal a = s.animalService.getAnimal(c.getInt("id", -1));
        if (!a.isPostedBy(c.user().getID())) {
            c.redirectError("/listings", "You can only edit/remove your own listings.");
            return;
        }
        c.html(listingForm(c, a, Map.of(), null));
    }

    private void saveEdit(Ctx c) throws Exception {
        int id = c.getInt("id", -1);
        List<Path> temps = new ArrayList<>();
        try {
            AnimalDetails details = readDetails(c);
            temps = Uploads.toTemp(c.filesOf("photos"));
            boolean replace = !temps.isEmpty();
            if (replace) {
                details.setPhotos(Uploads.paths(temps));
            }
            s.animalService.editAnimal(c.user(), id, details, replace);
            c.redirect("/animal?id=" + id, "Listing updated.");
        } catch (AdoptionException e) {
            Animal a = s.animalService.getAnimal(id);
            c.html(listingForm(c, a, c.asValues(), e.getMessage()));
        } finally {
            Uploads.delete(temps);
        }
    }

    // ------------------------------------------------------------ status and delete

    private void changeStatus(Ctx c) throws Exception {
        int id = c.getInt("id", -1);
        try {
            AdoptionStatus status = enumOf(AdoptionStatus.class, c.get("status"));
            s.animalService.updateStatus(c.user(), id, status);
            c.redirect("/animal?id=" + id, "Status updated.");
        } catch (AdoptionException e) {
            c.redirectError("/animal?id=" + id, e.getMessage());
        }
    }

    private void confirmDelete(Ctx c) throws Exception {
        Animal a = s.animalService.getAnimal(c.getInt("id", -1));
        if (!a.isPostedBy(c.user().getID())) {
            c.redirectError("/listings", "You can only edit/remove your own listings.");
            return;
        }
        String body = "<div class=\"confirm\"><h2 class=\"h2\">Remove " + View.esc(a.getName()) + "?</h2>"
                + "<p class=\"m\">This deletes the listing and its photos. This cannot be undone.</p>"
                + "<form class=\"stack\" method=\"post\" action=\"/listings/delete\">" + View.csrf(c)
                + "<input type=\"hidden\" name=\"id\" value=\"" + a.getID() + "\">"
                + View.button("Yes, remove it", "btn-d btn-w")
                + View.link("/animal?id=" + a.getID(), "Keep it", "btn-s btn-w") + "</form></div>";
        c.html(View.page(c, "Remove listing", "Remove listing", "/animal?id=" + a.getID(), "listings", body));
    }

    private void delete(Ctx c) throws Exception {
        try {
            s.animalService.removeAnimal(c.user(), c.getInt("id", -1));
            c.redirect("/listings", "Listing removed.");
        } catch (AdoptionException e) {
            c.redirectError("/listings", e.getMessage());
        }
    }
}
