package adoption.web;

import adoption.model.Animal;
import adoption.model.PublicProfile;

import java.util.ArrayList;
import java.util.List;

/* Public user profile: what any logged-in visitor may see about a user. Read-only. */
final class ProfilePages {

    private final Services s;
    private final WebApp app;

    ProfilePages(Services services, WebApp app) {
        this.s = services;
        this.app = app;
    }

    void register() {
        app.get("/user", this::show);
    }

    private void show(Ctx c) throws Exception {
        int id = c.getInt("id", -1);
        // Only the PublicProfile object is used here, so private data (email, address, age, hashes) is not even available to this page.
        PublicProfile p = s.auth.getPublicProfile(id);
        boolean own = id == c.user().getID();

        StringBuilder b = new StringBuilder();
        b.append("<div class=\"pcover\"><div class=\"cv\"></div><div class=\"pb\"><div>")
                .append(View.avatarOf(p.getPicturePath(), p.getInitials(), "xl")).append("</div><div class=\"ph-main\">")
                .append("<h2 class=\"h2\">").append(View.esc(p.getDisplayName())).append("</h2>");
        if (p.hasLocation()) {
            b.append("<div class=\"m row g4\">").append(View.icon(View.ICON_PIN).replace("class=\"ic\"", "class=\"ic ic16\""))
                    .append(View.esc(p.getLocation())).append("</div>");
        }
        if (p.hasBio()) {
            b.append("<p class=\"bio\">").append(View.esc(p.getBio())).append("</p>");
        } else {
            b.append("<p class=\"bio m\">This user has not written a bio yet.</p>");
        }

        List<String> chips = new ArrayList<>();
        if (!p.getInstagram().isBlank()) {
            chips.add("<a class=\"chipx\" rel=\"noopener noreferrer nofollow\" href=\"https://www.instagram.com/" + View.esc(p.getInstagram())
                    + "\"><b>Instagram</b> @" + View.esc(p.getInstagram()) + "</a>");
        }
        if (!p.getFacebook().isBlank()) {
            chips.add("<a class=\"chipx\" rel=\"noopener noreferrer nofollow\" href=\"https://www.facebook.com/" + View.esc(p.getFacebook())
                    + "\"><b>Facebook</b> " + View.esc(p.getFacebook()) + "</a>");
        }
        if (p.hasMobile()) {
            chips.add("<span class=\"chipx\"><b>Mobile</b> " + View.esc(p.getMobile()) + "</span>");
        }
        if (!chips.isEmpty()) {
            b.append("<div class=\"chips\">").append(String.join("", chips)).append("</div>");
        }

        if (own) {
            b.append("<div class=\"btnrow\">").append(View.link("/profile/edit", "Edit my profile", "btn-p btn-sm"))
                    .append(View.link("/profile", "Back to my profile", "btn-s btn-sm")).append("</div>")
                    .append("<div class=\"hint\">This is how other users see your profile.</div>");
        }
        b.append("</div></div></div>");

        List<Animal> listings = s.browse.getPublicListingsOf(id);
        b.append("<section class=\"sec\"><div class=\"sech\"><div><span class=\"kicker\">Listings</span><h2>Animals posted by ").append(View.esc(p.getDisplayName()))
                .append("</h2></div></div>");
        if (listings.isEmpty()) {
            b.append(View.empty(View.ICON_PAW, "No animals available", "This user has no animals listed for adoption right now.", null));
        } else {
            List<String> cards = new ArrayList<>();
            for (Animal a : listings) {
                cards.add(View.animalCard(a));
            }
            b.append(View.cards(cards));
        }
        b.append("</section>");

        c.html(View.page(c, p.getDisplayName(), own ? "My public profile" : "Profile", "/browse", own ? "profile" : "browse", b.toString()));
    }
}
