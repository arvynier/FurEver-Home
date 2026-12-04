package adoption.web;

import adoption.model.AdoptionApplication;
import adoption.model.Animal;
import adoption.model.User;

import java.util.List;
import java.util.Map;

/* Small HTML helpers shared by every page. All user text goes through esc(). */
final class View {

    private View() {
    }

    // ------------------------------------------------------------ basics

    static String esc(Object value) {
        if (value == null) {
            return "";
        }
        String s = String.valueOf(value);
        StringBuilder out = new StringBuilder(s.length() + 16);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '&' -> out.append("&amp;");
                case '<' -> out.append("&lt;");
                case '>' -> out.append("&gt;");
                case '"' -> out.append("&quot;");
                case '\'' -> out.append("&#39;");
                default -> out.append(c);
            }
        }
        return out.toString();
    }

    static String csrf(Ctx c) {
        return "<input type=\"hidden\" name=\"_csrf\" value=\"" + esc(c.session.csrf) + "\">";
    }

    static String photoUrl(String path) {
        return "/photo?p=" + Ctx.urlEncode(path);
    }

    static String val(Map<String, String> values, String key) {
        String v = values.get(key);
        return v == null ? "" : v;
    }

    // ------------------------------------------------------------ icons

    static String icon(String paths) {
        return "<svg class=\"ic\" viewBox=\"0 0 24 24\" aria-hidden=\"true\">" + paths + "</svg>";
    }

    static final String ICON_BACK = "<path d=\"M15 5l-7 7 7 7\"/>";
    static final String ICON_HOME = "<path d=\"M3 11l9-8 9 8v9a1 1 0 0 1-1 1h-5v-6H9v6H4a1 1 0 0 1-1-1z\"/>";
    static final String ICON_SEARCH = "<circle cx=\"11\" cy=\"11\" r=\"7\"/><path d=\"M21 21l-4.3-4.3\"/>";
    static final String ICON_PLUS = "<path d=\"M12 5v14M5 12h14\"/>";
    static final String ICON_DOC = "<rect x=\"5\" y=\"4\" width=\"14\" height=\"17\" rx=\"2\"/><path d=\"M9 4h6v3H9zM9 12h6M9 16h4\"/>";
    static final String ICON_USER = "<circle cx=\"12\" cy=\"8\" r=\"4\"/><path d=\"M4 21c0-4 4-6 8-6s8 2 8 6\"/>";
    static final String ICON_PAW = "<circle cx=\"5.5\" cy=\"10.5\" r=\"1.9\"/><circle cx=\"9.2\" cy=\"5.8\" r=\"1.9\"/><circle cx=\"14.8\" cy=\"5.8\" r=\"1.9\"/><circle cx=\"18.5\" cy=\"10.5\" r=\"1.9\"/><path d=\"M12 11.5c-3 0-5.6 3-5.6 5.3 0 1.6 1.3 2.3 2.8 2.3 1 0 1.6-.4 2.8-.4s1.8.4 2.8.4c1.5 0 2.8-.7 2.8-2.3 0-2.3-2.6-5.3-5.6-5.3z\"/>";
    static final String ICON_PIN = "<path d=\"M12 21s7-6 7-12a7 7 0 0 0-14 0c0 6 7 12 7 12z\"/><circle cx=\"12\" cy=\"9\" r=\"2.5\"/>";
    static final String ICON_CHECK = "<path d=\"M5 12l5 5 9-10\"/>";
    static final String ICON_BOOK = "<path d=\"M4 5a2 2 0 0 1 2-2h13v16H6a2 2 0 0 0-2 2zM4 19V5\"/>";
    static final String ICON_LIST = "<path d=\"M9 6h11M9 12h11M9 18h11M4 6h.01M4 12h.01M4 18h.01\"/>";

    // ------------------------------------------------------------ page frames

    /* A normal page: top menu, page title (with a back button when given), flash message, content. */
    static String page(Ctx c, String title, String heading, String back, String nav, String body) {
        StringBuilder h = new StringBuilder();
        head(h, title);
        h.append("<div class=\"site\">").append(topBar(c, nav)).append("<div class=\"page\">");
        if (heading != null) {
            h.append("<section class=\"banner\"><div class=\"in\">");
            if (back != null) {
                h.append("<a class=\"back\" href=\"").append(esc(back)).append("\" aria-label=\"Back\">")
                        .append(icon(ICON_BACK)).append("</a>");
            }
            h.append("<div><h1>").append(esc(heading)).append("</h1>");
            String sub = subtitleOf(heading);
            if (sub != null) {
                h.append("<p>").append(esc(sub)).append("</p>");
            }
            h.append("</div></div></section>");
        }
        flash(h, c);
        // Everything before <!--main--> is full width (used by the Home hero); the rest sits in the centered column.
        int split = body.indexOf("<!--main-->");
        if (split >= 0) {
            h.append(body, 0, split);
            body = body.substring(split + "<!--main-->".length());
        }
        h.append("<main class=\"main").append(heading == null ? " nobanner" : "").append("\">").append(body).append("</main></div>")
                .append(footer(c)).append("</div></body></html>");
        return h.toString();
    }

    private static String subtitleOf(String heading) {
        return switch (heading) {
            case "Browse animals" -> "Find a dog or cat that fits your home and your family.";
            case "Post an animal" -> "Tell adopters about the animal you want to rehome or list for adoption.";
            case "Edit listing" -> "Keep your listing accurate so adopters know what to expect.";
            case "My listings" -> "Manage the animals you have posted and their status.";
            case "Applications" -> "Track your applications and review the ones for your animals.";
            case "Apply to adopt" -> "Tell the poster about your home and your plans for the animal.";
            case "Readiness assessment" -> "A short check to help you prepare before you apply.";
            case "Care and cost guide" -> "What it takes to care for a dog or cat, and what it costs.";
            case "My profile" -> "Your account, and what other users can see about you.";
            case "Edit profile" -> "Update your details, your bio, and what you share publicly.";
            case "Review application" -> "Read the applicant's answers and decide.";
            default -> null;
        };
    }

    /* Login and register: split screen, blue panel on the left and the form on the right. */
    static String heroPage(Ctx c, String title, String subtitle, String sheet) {
        StringBuilder h = new StringBuilder();
        head(h, title);
        boolean register = "Register".equals(title);
        h.append("<div class=\"themefloat\">").append(themeToggle()).append("</div><div class=\"authbg2\"><div class=\"authsplit").append(register ? " wide" : "").append("\">")
                .append("<aside class=\"authleft\"><a class=\"logo wl\" href=\"/\"><span class=\"mark\">").append(icon(ICON_PAW))
                .append("</span>FurEver Home</a><div class=\"grow\"></div><h2>").append(esc(subtitle)).append("</h2>")
                .append("<div class=\"tg\">Responsible Pet Adoption and Rehoming</div>")
                .append("<ul><li>Browse animals that need a home</li><li>Take a short readiness assessment</li>")
                .append("<li>Apply, and track your application</li><li>Post an animal you need to rehome</li></ul>")
                .append("<div class=\"grow\"></div>")
                .append(register ? "<a class=\"btn\" href=\"/login\">Log in</a>" : "<a class=\"btn\" href=\"/register\">Create an account</a>")
                .append("</aside><section class=\"authright\">");
        flash(h, c);
        h.append(sheet).append("</section></div></div></body></html>");
        return h.toString();
    }

    private static String footer(Ctx c) {
        StringBuilder f = new StringBuilder("<footer class=\"foot\"><div class=\"in\"><div><a class=\"logo wl\" href=\"/\"><span class=\"mark\">")
                .append(icon(ICON_PAW)).append("</span>FurEver Home</a>")
                .append("<p class=\"tagline\">Responsible Pet Adoption and Rehoming. Every dog and cat deserves a prepared, loving home.</p></div>");
        if (c.loggedIn()) {
            f.append("<div><h4>Explore</h4><div class=\"links\"><a href=\"/browse\">Browse animals</a><a href=\"/listings/new\">Post an animal</a>")
                    .append("<a href=\"/assessment\">Readiness assessment</a><a href=\"/guide\">Care guide</a></div></div>")
                    .append("<div><h4>Your account</h4><div class=\"links\"><a href=\"/profile\">My profile</a><a href=\"/listings\">My listings</a>")
                    .append("<a href=\"/applications\">Applications</a></div></div>");
        }
        return f.append("</div><div class=\"copy\">FurEver Home. A Java OOP project.</div></footer>").toString();
    }

    /* Light / dark switch. Hidden until JavaScript is running (see theme.js), so the page stays usable without it. */
    static String themeToggle() {
        return "<button class=\"themebtn\" type=\"button\" data-theme-toggle aria-label=\"Switch between light and dark mode\" aria-pressed=\"false\">"
                + "<span class=\"tk\"></span>"
                + "<svg class=\"ic ts\" viewBox=\"0 0 24 24\" aria-hidden=\"true\"><circle cx=\"12\" cy=\"12\" r=\"4\"/><path d=\"M12 2v2M12 20v2M4.9 4.9l1.4 1.4M17.7 17.7l1.4 1.4M2 12h2M20 12h2M4.9 19.1l1.4-1.4M17.7 6.3l1.4-1.4\"/></svg>"
                + "<svg class=\"ic tm\" viewBox=\"0 0 24 24\" aria-hidden=\"true\"><path d=\"M21 13a9 9 0 1 1-10-10 7 7 0 0 0 10 10z\"/></svg></button>";
    }

    private static void head(StringBuilder h, String title) {
        h.append("<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"utf-8\">")
                .append("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">")
                .append("<title>").append(esc(title)).append(" | FurEver Home</title>")
                .append("<link rel=\"stylesheet\" href=\"/css/furever.css\"><script src=\"/js/theme.js\"></script>")
                .append("<script src=\"/js/main.js\" defer></script><script src=\"/js/navigation.js\" defer></script>")
                .append("<script src=\"/js/photo-viewer.js\" defer></script><script src=\"/js/animal-filters.js\" defer></script>")
                .append("<script src=\"/js/image-preview.js\" defer></script><script src=\"/js/form-validation.js\" defer></script>")
                .append("</head><body>");
    }

    private static void flash(StringBuilder h, Ctx c) {
        String message = c.session.takeFlash();
        if (message != null) {
            h.append("<div class=\"flash").append(c.session.isFlashBad() ? " bad" : "")
                    .append("\" role=\"status\">").append(esc(message)).append("</div>");
        }
    }

    private static String topBar(Ctx c, String active) {
        StringBuilder h = new StringBuilder("<header class=\"top\"><div class=\"in\">")
                .append("<a class=\"logo wl\" href=\"/\"><span class=\"mark\">").append(icon(ICON_PAW)).append("</span>FurEver Home</a>");
        if (!c.loggedIn()) {
            h.append("<nav class=\"menu\" aria-label=\"Main\"></nav><div class=\"who\">").append(themeToggle())
                    .append("<a class=\"btn btn-s btn-sm\" href=\"/login\">Log in</a>")
                    .append("<a class=\"btn btn-p btn-sm\" href=\"/register\">Register</a></div>");
        } else {
            User u = c.user();
            h.append("<nav class=\"menu\" id=\"mainmenu\" aria-label=\"Main\">")
                    .append(navLink("/", "home", active, "Home"))
                    .append(navLink("/browse", "browse", active, "Browse"))
                    .append(navLink("/listings", "listings", active, "My listings"))
                    .append(navLink("/applications", "apps", active, "Applications"))
                    .append(navLink("/assessment", "assessment", active, "Assessment"))
                    .append(navLink("/guide", "guide", active, "Care guide"))
                    .append("<a class=\"cta\" href=\"/listings/new\">+ Post an animal</a>")
                    .append("</nav><div class=\"who\">").append(themeToggle()).append("<details class=\"who-menu\"><summary>").append(avatar(u, "sm"))
                    .append("<span>").append(esc(u.getFirstName())).append("</span>")
                    .append("<svg class=\"ic caret\" viewBox=\"0 0 24 24\" aria-hidden=\"true\"><path d=\"M6 9l6 6 6-6\"/></svg></summary>")
                    .append("<div class=\"dropdown\"><div class=\"dhead\"><b>").append(esc(u.getFullName())).append("</b><span>")
                    .append(esc(u.getEmail())).append("</span></div>")
                    .append("<a href=\"/profile\">My profile</a><a href=\"/profile/edit\">Edit profile</a>")
                    .append("<a href=\"/user?id=").append(u.getID()).append("\">My public profile</a>")
                    .append("<a href=\"/listings\">My listings</a><a href=\"/applications\">My applications</a><hr>")
                    .append("<form method=\"post\" action=\"/logout\">").append(csrf(c))
                    .append("<button class=\"out\" type=\"submit\">Log out</button></form></div></details></div>")
                    .append("<button class=\"burger\" type=\"button\" data-nav-toggle aria-controls=\"mainmenu\" aria-expanded=\"false\" aria-label=\"Menu\">")
                    .append("<svg class=\"ic\" viewBox=\"0 0 24 24\" aria-hidden=\"true\"><path d=\"M4 7h16M4 12h16M4 17h16\"/></svg></button>");
        }
        return h.append("</div></header>").toString();
    }

    private static String navLink(String href, String key, String active, String label) {
        return "<a href=\"" + href + "\"" + (key.equals(active) ? " class=\"on\"" : "") + ">" + label + "</a>";
    }

    /* Animal cards in a responsive grid. */
    static String cards(List<String> cards) {
        return "<div class=\"cards\">" + String.join("", cards) + "</div>";
    }

    // ------------------------------------------------------------ form pieces

    static String input(String name, String label, String type, String value, String hint, boolean required) {
        return "<div class=\"field\"><label class=\"lbl\" for=\"" + name + "\">" + esc(label)
                + (required ? "" : " <span class=\"m\" style=\"font-weight:400\">(optional)</span>") + "</label>"
                + "<input class=\"input\" id=\"" + name + "\" name=\"" + name + "\" type=\"" + type + "\" value=\""
                + esc(value) + "\"" + (required ? " required" : "") + (type.equals("number") ? " step=\"any\" min=\"0\"" : "") + ">"
                + (hint == null ? "" : "<div class=\"hint\">" + esc(hint) + "</div>") + "</div>";
    }

    static String textarea(String name, String label, String value, String hint, boolean required) {
        return "<div class=\"field\"><label class=\"lbl\" for=\"" + name + "\">" + esc(label)
                + (required ? "" : " <span class=\"m\" style=\"font-weight:400\">(optional)</span>") + "</label>"
                + "<textarea class=\"input textarea\" id=\"" + name + "\" name=\"" + name + "\" rows=\"3\""
                + (required ? " required" : "") + ">" + esc(value) + "</textarea>"
                + (hint == null ? "" : "<div class=\"hint\">" + esc(hint) + "</div>") + "</div>";
    }

    /* Pill-style radio group. options: value -> label (in order). */
    static String choice(String name, String label, List<String[]> options, String selected, boolean required) {
        StringBuilder h = new StringBuilder("<div class=\"field\"><div class=\"lbl\">" + esc(label) + "</div><div class=\"choice\">");
        boolean first = true;
        for (String[] o : options) {
            h.append("<label><input type=\"radio\" name=\"").append(name).append("\" value=\"").append(esc(o[0])).append("\"")
                    .append(o[0].equals(selected) ? " checked" : "")
                    .append(required && first ? " required" : "").append("><span>").append(esc(o[1])).append("</span></label>");
            first = false;
        }
        return h.append("</div></div>").toString();
    }

    static String checkbox(String name, String label, boolean on) {
        return "<label class=\"opt\"><input type=\"checkbox\" name=\"" + name + "\" value=\"true\"" + (on ? " checked" : "")
                + "><span class=\"box\"></span><span>" + esc(label) + "</span></label>";
    }

    static <E extends Enum<E>> List<String[]> enumOptions(E[] values) {
        java.util.ArrayList<String[]> list = new java.util.ArrayList<>();
        for (E v : values) {
            list.add(new String[]{v.name(), v.toString()});
        }
        return list;
    }

    static String button(String label, String cls) {
        return "<button class=\"btn " + cls + "\" type=\"submit\">" + esc(label) + "</button>";
    }

    static String link(String href, String label, String cls) {
        return "<a class=\"btn " + cls + "\" href=\"" + esc(href) + "\">" + esc(label) + "</a>";
    }

    static String kv(String key, String value) {
        return "<div class=\"kv\"><span class=\"k\">" + esc(key) + "</span><span class=\"v\">" + esc(value) + "</span></div>";
    }

    static String seg(String[][] tabs, String active) {
        StringBuilder h = new StringBuilder("<div class=\"seg\">");
        for (String[] t : tabs) {
            h.append("<a href=\"").append(esc(t[0])).append("\"").append(t[2].equals(active) ? " class=\"on\"" : "")
                    .append(">").append(esc(t[1])).append("</a>");
        }
        return h.append("</div>").toString();
    }

    // ------------------------------------------------------------ animals

    static String statusPill(Animal.AdoptionStatus status) {
        String cls = switch (status) {
            case AVAILABLE -> "p-avail";
            case PENDING -> "p-pending";
            case ADOPTED -> "p-adopted";
        };
        return "<span class=\"pill " + cls + "\">" + esc(status) + "</span>";
    }

    static String appPill(AdoptionApplication.Status status) {
        String cls = switch (status) {
            case PENDING -> "p-pending";
            case APPROVED -> "p-ok";
            case REJECTED -> "p-no";
        };
        String label = switch (status) {
            case PENDING -> "Pending";
            case APPROVED -> "Approved";
            case REJECTED -> "Rejected";
        };
        return "<span class=\"pill " + cls + "\">" + label + "</span>";
    }

    static String cover(Animal a, int w, int h) {
        List<String> photos = a.getPhotos();
        if (photos.isEmpty()) {
            return "<div class=\"ph-ph\" style=\"width:" + w + "px;height:" + h + "px;border-radius:14px\">" + icon(ICON_PAW) + "</div>";
        }
        return "<img class=\"ph\" style=\"width:" + w + "px;height:" + h + "px;border-radius:14px\" src=\""
                + esc(photoUrl(photos.get(0))) + "\" alt=\"" + esc(a.getType()) + " named " + esc(a.getName()) + "\">";
    }

    static String animalCard(Animal a) {
        return animalCard(a, null);
    }

    /*
     * Vertical animal card. The whole card opens the animal (stretched link).
     * When a poster is given, a separate "Posted by" link opens that poster's public profile.
     */
    static String animalCard(Animal a, User poster) {
        String by = poster == null ? "" : "<a class=\"byline\" href=\"/user?id=" + poster.getID() + "\">"
                + avatar(poster, "xs") + "<span>Posted by <b>" + esc(poster.getFullName()) + "</b></span></a>";
        String search = (a.getName() + " " + a.getBreed() + " " + a.getLocation() + " " + a.getType()).toLowerCase();
        String img = a.getPhotos().isEmpty()
                ? "<div class=\"ph-ph\">" + icon(ICON_PAW) + "</div>"
                : "<img src=\"" + esc(photoUrl(a.getPhotos().get(0))) + "\" alt=\"" + esc(a.getType()) + " named " + esc(a.getName()) + "\" loading=\"lazy\">";
        return "<article class=\"card acard\" data-card data-type=\"" + a.getType().name() + "\" data-listing=\"" + a.getListingType().name()
                + "\" data-status=\"" + a.getStatus().name() + "\" data-vacc=\""
                + (a.getVaccinationStatus() == Animal.VaccinationStatus.VACCINATED) + "\" data-spay=\"" + a.isSpayedNeutered()
                + "\" data-search=\"" + esc(search) + "\">"
                + "<a class=\"stretch\" href=\"/animal?id=" + a.getID() + "\" aria-label=\"View " + esc(a.getName()) + "\"></a>"
                + "<div class=\"cimg\">" + img
                + "<span class=\"tag " + (a.getListingType() == Animal.ListingType.ADOPTION ? "t-ad" : "t-re") + "\">" + esc(a.getListingType()) + "</span>"
                + statusPill(a.getStatus()) + "</div>"
                + "<div class=\"info\"><div class=\"h3\">" + esc(a.getName()) + "</div>"
                + "<div class=\"sm\">" + esc(a.getType()) + " · " + esc(a.getBreed()) + "</div>"
                + "<div class=\"meta\"><span class=\"tag\">" + esc(a.getAgeDisplay()) + "</span><span class=\"tag\">" + esc(a.getSex()) + "</span></div>"
                + "<div class=\"where\">" + icon(ICON_PIN).replace("class=\"ic\"", "class=\"ic ic16\"") + esc(a.getLocation()) + "</div>"
                + by + "</div></article>";
    }

    /* Friendly empty state. */
    static String empty(String iconPaths, String title, String text, String buttonHtml) {
        return "<div class=\"empty\"><div class=\"eic\">" + icon(iconPaths) + "</div><h3>" + esc(title) + "</h3><p>" + esc(text) + "</p>"
                + (buttonHtml == null ? "" : buttonHtml) + "</div>";
    }

    static String avatar(User u, String size) {
        return avatarOf(u.getProfilePicturePath(), initials(u), size);
    }

    /* Round picture, or the initials when there is no picture. */
    static String avatarOf(String picturePath, String initials, String size) {
        if (picturePath != null && picturePath.startsWith("uploads/")) {
            return "<img class=\"avimg av " + size + "\" src=\"" + esc(photoUrl(picturePath)) + "\" alt=\"\">";
        }
        return "<span class=\"av " + size + "\">" + esc(initials) + "</span>";
    }

    static String initials(User u) {
        String f = u.getFirstName().isBlank() ? "?" : u.getFirstName().substring(0, 1);
        String l = u.getLastName().isBlank() ? "" : u.getLastName().substring(0, 1);
        return (f + l).toUpperCase();
    }

    static String notice(String message, boolean bad) {
        return "<div class=\"notice" + (bad ? " bad" : "") + "\"><span>" + message + "</span></div>";
    }

    static String bar(int value, int max) {
        int pct = max <= 0 ? 0 : Math.max(0, Math.min(100, value * 100 / max));
        return "<div class=\"bar\"><i style=\"width:" + pct + "%\"></i></div>";
    }
}
