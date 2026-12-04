package adoption.web;

import adoption.exception.AdoptionException;
import adoption.exception.AdoptionException.ValidationException;
import adoption.model.Animal;
import adoption.model.User;
import adoption.utility.FileStorage;
import adoption.utility.InputValidator;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/* Feature 1: welcome, register, login, logout and profile. Also the home page. */
final class AuthPages {

    private final Services s;
    private final WebApp app;

    AuthPages(Services services, WebApp app) {
        this.s = services;
        this.app = app;
    }

    void register() {
        app.get("/", this::home);
        app.get("/login", c -> c.html(loginPage(c, "")));
        app.post("/login", this::doLogin);
        app.get("/register", c -> c.html(registerPage(c, Map.of())));
        app.post("/register", this::doRegister);
        app.post("/logout", this::logout);
        app.get("/profile", c -> c.html(profilePage(c)));
        app.get("/profile/edit", c -> c.html(editProfilePage(c, Map.of())));
        app.post("/profile", this::saveProfile);
    }

    // ------------------------------------------------------------ home

    private void home(Ctx c) throws Exception {
        if (!c.loggedIn()) {
            c.redirect("/login");
            return;
        }
        List<Animal> latest = s.browse.browse(null);
        Animal featured = null;
        for (Animal a : latest) {
            if (!a.getPhotos().isEmpty()) {
                featured = a;
                break;
            }
        }
        StringBuilder b = new StringBuilder();
        boolean in = c.loggedIn();

        String headline = in
                ? "Hello, <em>" + View.esc(c.user().getFirstName()) + "</em>"
                : "Find a pet to <em>adopt</em>, or help one find a new home";
        String intro = in
                ? "What would you like to do today?"
                : "Find a pet to adopt, or help one find a new home. "
                + "Every adopter takes a short readiness assessment first, so each animal goes to a prepared family.";
        long dogs = latest.stream().filter(x -> x.getType().name().equals("DOG")).count();
        long cats = latest.stream().filter(x -> x.getType().name().equals("CAT")).count();
        b.append("<section class=\"hero\"><div class=\"in\"><div class=\"col g16\"><span class=\"eyebrow\">Responsible Pet Adoption and Rehoming</span>")
                .append("<h1>").append(headline).append("</h1><p>").append(intro).append("</p>")
                .append("<div class=\"ctas\">").append(View.link("/browse", "Browse animals", "btn-p"))
                .append(View.link("/listings/new", "Post an animal", "btn-s")).append("</div>")
                .append("<div class=\"herostats\"><div><b>").append(latest.size()).append("</b><span>animals available now</span></div>")
                .append("<div><b>").append(dogs).append("</b><span>dogs</span></div><div><b>").append(cats).append("</b><span>cats</span></div></div></div>")
                .append("<div class=\"herovis\"><div class=\"ring\"></div><div class=\"blob\"></div><div class=\"photo\">");
        if (featured != null) {
            b.append("<img src=\"").append(View.esc(View.photoUrl(featured.getPhotos().get(0)))).append("\" alt=\"")
                    .append(View.esc(featured.getType())).append(" named ").append(View.esc(featured.getName())).append("\">");
        } else {
            b.append(View.icon(View.ICON_PAW));
        }
        b.append("</div>");
        if (featured != null) {
            b.append("<div class=\"floatcard a\"><span class=\"ok\">").append(View.icon(View.ICON_CHECK)).append("</span><div>")
                    .append(View.esc(featured.getName())).append("<small>").append(View.esc(featured.getBreed()))
                    .append(" · ").append(View.esc(featured.getListingType())).append("</small></div></div>");
        }
        b.append("<div class=\"floatcard b\"><span class=\"ok\">").append(View.icon(View.ICON_PAW)).append("</span><div>Every adopter is reviewed<small>by the animal's poster</small></div></div>")
                .append("</div></div></section><!--main-->");

        b.append("<div class=\"cats\">")
                .append(cat("/browse?type=DOG", "Dogs", "Loyal companions"))
                .append(cat("/browse?type=CAT", "Cats", "Calm housemates"))
                .append(cat("/browse?listing=ADOPTION", "Adoption", "Ready for a new home"))
                .append(cat("/browse?listing=REHOMING", "Rehoming", "Owners who need help"))
                .append("</div>");

        b.append("<div class=\"quick\">")
                .append(quick("/listings/new", View.ICON_PLUS, "Post an animal"))
                .append(quick("/listings", View.ICON_LIST, "My listings"))
                .append(quick("/assessment", View.ICON_CHECK, "Readiness assessment"))
                .append(quick("/applications", View.ICON_DOC, "Applications"))
                .append(quick("/guide", View.ICON_BOOK, "Care and costs")).append("</div>");

        b.append("<section class=\"sec\"><div class=\"sech\"><div><span class=\"kicker\">Newly posted</span><h2>Meet animals looking for a home</h2></div>")
                .append("<a class=\"link\" href=\"/browse\">See all animals</a></div>");
        if (latest.isEmpty()) {
            b.append(View.empty(View.ICON_PAW, "No animals yet", "No animals are available right now. Check back soon, or post one yourself.",
                    View.link("/listings/new", "Post an animal", "btn-p")));
        }
        List<String> latestCards = new java.util.ArrayList<>();
        for (int i = 0; i < Math.min(5, latest.size()); i++) {
            latestCards.add(View.animalCard(latest.get(i), s.posterOf(latest.get(i))));
        }
        b.append(latest.size() >= 5 ? "<div class=\"bento\">" + String.join("", latestCards) + "</div>" : View.cards(latestCards)).append("</section>");

        b.append("<section class=\"sec\"><div class=\"sech\"><div><span class=\"kicker\">Simple and responsible</span><h2>How adoption works</h2></div></div><div class=\"timeline\">")
                .append(step("1", "Browse animals", "Find an animal that fits your home."))
                .append(step("2", "Take the readiness assessment", "A short questionnaire before you apply."))
                .append(step("3", "Apply", "Submit your application with your assessment result."))
                .append(step("4", "Poster decides", "The poster approves or rejects, and you track the status."))
                .append("</div></section>");

        b.append("<section class=\"own\"><div><h2>Responsible pet ownership</h2>")
                .append("<p>Read basic pet care information and the estimated long-term costs before you apply, ")
                .append("so you know the commitment of caring for an animal for life.</p></div>")
                .append(View.link("/guide", "Read the care guide", "btn-pe")).append("</section>");

        c.html(View.page(c, in ? "Home" : "Welcome", null, null, "home", b.toString()));
    }

    private String step(String n, String title, String text) {
        return "<div class=\"tstep\"><span class=\"num\">" + n + "</span><b>" + title + "</b><span>" + text + "</span></div>";
    }

    private String cat(String href, String title, String sub) {
        return "<a class=\"cat\" href=\"" + href + "\"><span class=\"ci\">" + View.icon(View.ICON_PAW) + "</span><span><b>" + title
                + "</b><span>" + sub + "</span></span></a>";
    }

    private String quick(String href, String icon, String label) {
        return "<a href=\"" + href + "\"><span class=\"ci\">" + View.icon(icon) + "</span>" + label + "</a>";
    }

    private String tile(String href, String icon, String title, String sub) {
        return "<a class=\"tile\" href=\"" + href + "\">" + View.icon(icon) + "<b>" + title + "</b><span class=\"sub\">" + sub + "</span></a>";
    }

    // ------------------------------------------------------------ login

    private String loginPage(Ctx c, String email) {
        String sheet = "<h2 class=\"h2\">Log in</h2>"
                + "<form method=\"post\" action=\"/login\" class=\"col g16\" data-validate>" + View.csrf(c)
                + View.input("email", "Email address", "email", email, null, true)
                + View.input("password", "Password", "password", "", null, true)
                + View.button("Log in", "btn-p btn-w") + "</form>"
                + "<p class=\"tc m\">New here? <a class=\"link\" href=\"/register\">Create an account</a></p>";
        return View.heroPage(c, "Log in", "Welcome back", sheet);
    }

    private void doLogin(Ctx c) throws Exception {
        try {
            User user = s.auth.login(c.get("email"), c.get("password"));
            c.session.setUser(user);
            c.redirect("/", "Welcome back, " + user.getFirstName() + ".");
        } catch (AdoptionException e) {
            c.session.setFlash(e.getMessage(), true);
            c.html(loginPage(c, c.get("email")));
        }
    }

    private void logout(Ctx c) throws Exception {
        app.endSession(c.session);
        c.redirect("/login");
    }

    // ------------------------------------------------------------ register

    private String registerPage(Ctx c, Map<String, String> v) {
        String sheet = "<h2 class=\"h2\">Create an account</h2>"
                + "<form method=\"post\" action=\"/register\" enctype=\"multipart/form-data\" class=\"fgrid\" data-validate>" + View.csrf(c)
                + "<div class=\"grid2\">" + View.input("firstName", "First name", "text", View.val(v, "firstName"), null, true)
                + View.input("lastName", "Last name", "text", View.val(v, "lastName"), null, true) + "</div>"
                + View.input("email", "Email address", "email", View.val(v, "email"), null, true)
                + View.input("password", "Password", "password", "", "At least 8 characters, with letters and numbers.", true)
                + View.input("confirm", "Confirm password", "password", "", null, true)
                + View.input("mobile", "Mobile number", "text", View.val(v, "mobile"), "Example: 09XXXXXXXXX", true)
                + View.input("age", "Age", "number", View.val(v, "age"), "You must be at least 18.", true)
                + View.input("address", "Address", "text", View.val(v, "address"), null, true)
                + "<div class=\"field\"><label class=\"lbl\" for=\"picture\">Profile picture <span class=\"m\" style=\"font-weight:400\">(optional)</span></label>"
                + "<input class=\"input\" id=\"picture\" name=\"picture\" type=\"file\" accept=\".jpg,.jpeg,.png"
                + "\" data-preview=\"regprev\"><div class=\"hint\">JPG or PNG.</div><div class=\"fv-msg\" id=\"regprev-msg\" hidden></div>"
                + "<div class=\"prevbox\" id=\"regprev\"></div></div>"
                + View.button("Create account", "btn-p btn-w") + "</form>"
                + "<p class=\"tc m\">Already have an account? <a class=\"link\" href=\"/login\">Log in</a></p>";
        return View.heroPage(c, "Register", "Join FurEver Home", sheet);
    }

    private void doRegister(Ctx c) throws Exception {
        String savedPhoto = null;
        try {
            if (!c.get("password").equals(c.get("confirm"))) {
                throw new ValidationException("Passwords do not match.");
            }
            int age = parseNumber(c.get("age"));
            savedPhoto = storePicture(c);

            s.auth.register(c.get("firstName"), c.get("lastName"), c.get("email"), c.get("password"),
                    c.get("mobile"), age, c.get("address"), savedPhoto);

            User user = s.auth.login(c.get("email"), c.get("password"));
            c.session.setUser(user);
            c.redirect("/", "Registration successful! Welcome, " + user.getFullName() + ".");
        } catch (AdoptionException e) {
            FileStorage.deletePhoto(savedPhoto);
            c.session.setFlash(e.getMessage(), true);
            c.html(registerPage(c, c.asValues()));
        }
    }

    static int parseNumber(String text) throws ValidationException {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new ValidationException("Please enter a valid number.");
        }
    }

    /* Saves the uploaded picture into uploads/ and returns its path, or null if none was chosen. */
    private String storePicture(Ctx c) throws Exception {
        List<Multipart.Part> uploads = c.filesOf("picture");
        if (uploads.isEmpty()) {
            return null;
        }
        InputValidator.validateProfilePicture(uploads.get(0).fileName);
        Path temp = Uploads.toTemp(uploads.get(0));
        try {
            return FileStorage.savePhoto(temp.toString(), "profile");
        } finally {
            Uploads.delete(List.of(temp));
        }
    }

    // ------------------------------------------------------------ profile

    /* My Profile: what the account holds, and a preview link of the public version. */
    private String profilePage(Ctx c) {
        User u = c.user();
        StringBuilder b = new StringBuilder();
        b.append("<div class=\"pcover\"><div class=\"cv\"></div><div class=\"pb\"><div>").append(View.avatar(u, "xl")).append("</div><div class=\"ph-main\">")
                .append("<h2 class=\"h2\">").append(View.esc(u.getFullName())).append("</h2>")
                .append("<div class=\"m\">").append(View.esc(u.getEmail())).append("</div>");
        if (!u.getBio().isBlank()) {
            b.append("<p class=\"bio\">").append(View.esc(u.getBio())).append("</p>");
        } else {
            b.append("<p class=\"bio m\">You have not written a bio yet. Tell adopters a little about yourself.</p>");
        }
        b.append("<div class=\"btnrow\">").append(View.link("/profile/edit", "Edit profile", "btn-p btn-sm"))
                .append(View.link("/user?id=" + u.getID(), "See my public profile", "btn-s btn-sm")).append("</div></div></div></div>");

        b.append("<div class=\"infogrid\">");
        b.append("<div class=\"card pad20\"><h2 class=\"h3\" style=\"margin-bottom:8px\">Private details</h2>")
                .append("<div class=\"hint\" style=\"margin-bottom:6px\">Only you can see these on this page.</div>")
                .append(View.kv("Age", String.valueOf(u.getAge())))
                .append(View.kv("Mobile", u.getMobileNumber()))
                .append(View.kv("Address", u.getAddress())).append("</div>");
        b.append("<div class=\"card pad20\"><h2 class=\"h3\" style=\"margin-bottom:8px\">What others can see</h2>")
                .append(View.kv("Display name", u.getFullName()))
                .append(View.kv("Bio", u.getBio().isBlank() ? "Not set" : "Shown"))
                .append(View.kv("Instagram", u.getInstagram().isBlank() ? "Not set" : "@" + u.getInstagram()))
                .append(View.kv("Facebook", u.getFacebook().isBlank() ? "Not set" : u.getFacebook()))
                .append(View.kv("Public location", u.isShowLocation() && !u.getPublicLocation().isBlank() ? u.getPublicLocation() : "Hidden"))
                .append(View.kv("Mobile number", u.isShowMobile() ? "Visible on public profile" : "Hidden"))
                .append("</div>");
        b.append("<div class=\"qgrid\">").append(tile("/listings", View.ICON_LIST, "My listings", "Your animals"))
                .append(tile("/applications", View.ICON_DOC, "My applications", "Track and review"))
                .append(tile("/assessment", View.ICON_CHECK, "Readiness test", "Your score"))
                .append(tile("/guide", View.ICON_BOOK, "Care and costs", "Guide")).append("</div>");
        b.append("</div>");
        return View.page(c, "My profile", "My profile", null, "profile", b.toString());
    }

    private String editProfilePage(Ctx c, Map<String, String> v) {
        User u = c.user();
        boolean editing = !v.isEmpty();
        String first = editing ? View.val(v, "firstName") : u.getFirstName();
        String last = editing ? View.val(v, "lastName") : u.getLastName();
        String mobile = editing ? View.val(v, "mobile") : u.getMobileNumber();
        String age = editing ? View.val(v, "age") : String.valueOf(u.getAge());
        String address = editing ? View.val(v, "address") : u.getAddress();
        String bio = editing ? View.val(v, "bio") : u.getBio();
        String instagram = editing ? View.val(v, "instagram") : u.getInstagram();
        String facebook = editing ? View.val(v, "facebook") : u.getFacebook();
        String location = editing ? View.val(v, "publicLocation") : u.getPublicLocation();
        boolean showLocation = editing ? v.containsKey("showLocation") : u.isShowLocation();
        boolean showMobile = editing ? v.containsKey("showMobile") : u.isShowMobile();

        StringBuilder b = new StringBuilder();
        b.append("<form class=\"card formcard\" method=\"post\" action=\"/profile\" enctype=\"multipart/form-data\" data-validate>").append(View.csrf(c));

        b.append("<section class=\"fsec\"><div class=\"fhead\"><span class=\"fnum\">1</span><h2>Profile picture</h2><p>Shown on your profile and on your listings.</p></div>")
                .append("<div class=\"fbody\"><div class=\"picrow\"><div class=\"prevbox\" id=\"avprev\">").append(View.avatar(u, "xl"))
                .append("</div><div class=\"col g8\"><div class=\"field\"><label class=\"lbl\" for=\"picture\">Upload or change picture <span class=\"m\" style=\"font-weight:400\">(optional, JPG or PNG)</span></label>")
                .append("<input class=\"input\" id=\"picture\" name=\"picture\" type=\"file\" accept=\".jpg,.jpeg,.png\" data-preview=\"avprev\">")
                .append("<div class=\"fv-msg\" id=\"avprev-msg\" hidden></div></div>");
        if (u.hasProfilePicture()) {
            b.append(View.checkbox("removePicture", "Remove my current picture", false));
        }
        b.append("</div></div></div></section>");

        b.append("<section class=\"fsec\"><div class=\"fhead\"><span class=\"fnum\">2</span><h2>Account details</h2><p>Your name is your display name. The email and password cannot be changed.</p></div><div class=\"fbody\">")
                .append("<div class=\"grid2\">").append(View.input("firstName", "First name", "text", first, null, true))
                .append(View.input("lastName", "Last name", "text", last, null, true)).append("</div>")
                .append(View.input("mobile", "Mobile number", "text", mobile, null, true))
                .append(View.input("age", "Age", "number", age, null, true))
                .append(View.input("address", "Address", "text", address, "Private. Never shown on your public profile.", true))
                .append("</div></section>");

        b.append("<section class=\"fsec\"><div class=\"fhead\"><span class=\"fnum\">3</span><h2>Public profile</h2><p>Other logged-in users can see this part on your public profile.</p></div><div class=\"fbody\">")
                .append(View.textarea("bio", "Bio", bio, "Up to 300 characters. Tell adopters about yourself and your experience with animals.", false)
                        .replace("<textarea ", "<textarea data-maxlength=\"300\" "))
                .append("<div class=\"grid2\">").append(View.input("instagram", "Instagram handle", "text", instagram, "Example: furever.home", false))
                .append(View.input("facebook", "Facebook handle", "text", facebook, "Example: juan.delacruz", false)).append("</div>")
                .append(View.input("publicLocation", "Public location", "text", location, "City or municipality only, for example Lipa City. This is separate from your private address.", false))
                .append(View.checkbox("showLocation", "Show this public location on my public profile", showLocation))
                .append("</div></section>");

        b.append("<section class=\"fsec\"><div class=\"fhead\"><span class=\"fnum\">4</span><h2>Mobile number privacy</h2><p>You decide whether your number appears on your public profile.</p></div><div class=\"fbody\">")
                .append("<div class=\"warn\"><b>Privacy warning.</b> If you turn this on, your mobile number will be visible to every logged-in user who opens your public profile. ")
                .append("It stays hidden unless you choose to show it. This does not change what your animal listings already show.</div>")
                .append(View.checkbox("showMobile", "Show my mobile number on my public profile", showMobile))
                .append("</div></section>");

        b.append("<div class=\"formfoot\">").append(View.button("Save changes", "btn-p"))
                .append(View.link("/profile", "Cancel", "btn-s")).append("</div></form>");
        return View.page(c, "Edit profile", "Edit profile", "/profile", "profile", b.toString());
    }

    private void saveProfile(Ctx c) throws Exception {
        User current = c.user();
        String newPhoto = null;
        try {
            int age = parseNumber(c.get("age"));
            String picture = current.getProfilePicturePath();
            boolean replaced = false;

            if (c.checked("removePicture")) {
                picture = null;
                replaced = true;
            }
            if (!c.filesOf("picture").isEmpty()) {
                newPhoto = storePicture(c);
                picture = newPhoto;
                replaced = true;
            }

            User updated = s.auth.updateProfile(current, c.get("firstName"), c.get("lastName"),
                    c.get("mobile"), age, c.get("address"), picture,
                    c.get("bio"), c.get("instagram"), c.get("facebook"), c.get("publicLocation"),
                    c.checked("showLocation"), c.checked("showMobile"));

            if (replaced && current.hasProfilePicture()
                    && current.getProfilePicturePath().startsWith("uploads/")) {
                FileStorage.deletePhoto(current.getProfilePicturePath());
            }
            c.session.setUser(updated);
            c.redirect("/profile", "Profile updated successfully.");
        } catch (AdoptionException e) {
            FileStorage.deletePhoto(newPhoto);
            c.session.setFlash(e.getMessage(), true);
            c.html(editProfilePage(c, c.asValues()));
        }
    }
}
