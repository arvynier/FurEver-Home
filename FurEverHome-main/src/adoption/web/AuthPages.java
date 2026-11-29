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
        app.get("/profile", c -> c.html(profilePage(c, Map.of())));
        app.post("/profile", this::saveProfile);
    }

    // ------------------------------------------------------------ home

    private void home(Ctx c) throws Exception {
        if (!c.loggedIn()) {
            String sheet = "<h2 class=\"h2\">Welcome</h2>"
                    + "<p class=\"m\">Find a pet to adopt, or help one find a new home. "
                    + "Every adopter takes a short readiness assessment first, so each animal goes to a prepared family.</p>"
                    + "<div class=\"stack\">" + View.link("/register", "Create an account", "btn-p btn-w")
                    + View.link("/login", "Log in", "btn-s btn-w") + "</div>";
            c.html(View.heroPage(c, "Welcome", "Responsible Pet Adoption and Rehoming", sheet));
            return;
        }

        User user = c.user();
        StringBuilder b = new StringBuilder();
        b.append("<div><div class=\"h2\">Hello, ").append(View.esc(user.getFirstName())).append("</div>")
                .append("<div class=\"m\">What would you like to do today?</div></div>");
        b.append("<div class=\"qgrid\">")
                .append(tile("/browse", View.ICON_SEARCH, "Browse animals", "Find a pet"))
                .append(tile("/listings/new", View.ICON_PLUS, "Post an animal", "Rehome or list"))
                .append(tile("/listings", View.ICON_LIST, "My listings", "Manage your animals"))
                .append(tile("/assessment", View.ICON_CHECK, "Readiness test", "Before you apply"))
                .append(tile("/applications", View.ICON_DOC, "Applications", "Track and review"))
                .append(tile("/guide", View.ICON_BOOK, "Care and costs", "Be prepared"))
                .append("</div>");

        List<Animal> latest = s.browse.browse(null);
        b.append("<div class=\"sec-h\"><h2 class=\"h3\">Newly posted</h2><a class=\"link\" href=\"/browse\">See all</a></div>");
        if (latest.isEmpty()) {
            b.append("<p class=\"m\">No animals are available right now.</p>");
        }
        List<String> latestCards = new java.util.ArrayList<>();
        for (int i = 0; i < Math.min(6, latest.size()); i++) {
            latestCards.add(View.animalCard(latest.get(i)));
        }
        b.append(View.cards(latestCards));
        c.html(View.page(c, "Home", null, null, "home", b.toString()));
    }

    private String tile(String href, String icon, String title, String sub) {
        return "<a class=\"tile\" href=\"" + href + "\">" + View.icon(icon) + "<b>" + title + "</b><span class=\"sub\">" + sub + "</span></a>";
    }

    // ------------------------------------------------------------ login

    private String loginPage(Ctx c, String email) {
        String sheet = "<h2 class=\"h2\">Log in</h2>"
                + "<form method=\"post\" action=\"/login\" class=\"col g16\">" + View.csrf(c)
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
                + "<form method=\"post\" action=\"/register\" enctype=\"multipart/form-data\" class=\"fgrid\">" + View.csrf(c)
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
                + "\"><div class=\"hint\">JPG or PNG.</div></div>"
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

    private String profilePage(Ctx c, Map<String, String> v) {
        User u = c.user();
        boolean editing = !v.isEmpty();
        String first = editing ? View.val(v, "firstName") : u.getFirstName();
        String last = editing ? View.val(v, "lastName") : u.getLastName();
        String mobile = editing ? View.val(v, "mobile") : u.getMobileNumber();
        String age = editing ? View.val(v, "age") : String.valueOf(u.getAge());
        String address = editing ? View.val(v, "address") : u.getAddress();

        StringBuilder b = new StringBuilder();
        b.append("<div class=\"cols2\"><div class=\"col-stack\">");
        b.append("<div class=\"col g8\" style=\"align-items:center\">").append(View.avatar(u, "lg"))
                .append("<div class=\"h2\">").append(View.esc(u.getFullName())).append("</div>")
                .append("<div class=\"m\">").append(View.esc(u.getEmail())).append("</div></div>");
        b.append("<div class=\"card pad\">").append(View.kv("Age", String.valueOf(u.getAge())))
                .append(View.kv("Mobile", u.getMobileNumber())).append(View.kv("Address", u.getAddress())).append("</div>");
        b.append("<div class=\"qgrid\">").append(tile("/listings", View.ICON_LIST, "My listings", "Your animals"))
                .append(tile("/assessment", View.ICON_CHECK, "Readiness test", "Your score"))
                .append(tile("/guide", View.ICON_BOOK, "Care and costs", "Guide")).append("</div>");
        b.append("</div><div class=\"col-stack\">");

        b.append("<div class=\"card pad20\"><h2 class=\"h3\" style=\"margin-bottom:12px\">Edit profile</h2>")
                .append("<form method=\"post\" action=\"/profile\" enctype=\"multipart/form-data\" class=\"fgrid\">").append(View.csrf(c))
                .append("<div class=\"grid2\">").append(View.input("firstName", "First name", "text", first, null, true))
                .append(View.input("lastName", "Last name", "text", last, null, true)).append("</div>")
                .append(View.input("mobile", "Mobile number", "text", mobile, null, true))
                .append(View.input("age", "Age", "number", age, null, true))
                .append(View.input("address", "Address", "text", address, null, true))
                .append("<div class=\"hint\">The email and password cannot be changed.</div>")
                .append("<div class=\"field\"><label class=\"lbl\" for=\"picture\">New profile picture <span class=\"m\" style=\"font-weight:400\">(optional)</span></label>")
                .append("<input class=\"input\" id=\"picture\" name=\"picture\" type=\"file\" accept=\".jpg,.jpeg,.png\"></div>");
        if (u.hasProfilePicture()) {
            b.append(View.checkbox("removePicture", "Remove my current picture", false));
        }
        b.append(View.button("Save changes", "btn-p btn-w")).append("</form></div>");
        b.append("</div></div>");
        return View.page(c, "Profile", "Profile", null, "profile", b.toString());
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
                    c.get("mobile"), age, c.get("address"), picture);

            if (replaced && current.hasProfilePicture()
                    && current.getProfilePicturePath().startsWith("uploads/")) {
                FileStorage.deletePhoto(current.getProfilePicturePath());
            }
            c.session.setUser(updated);
            c.redirect("/profile", "Profile updated successfully.");
        } catch (AdoptionException e) {
            FileStorage.deletePhoto(newPhoto);
            c.session.setFlash(e.getMessage(), true);
            c.html(profilePage(c, c.asValues()));
        }
    }
}
