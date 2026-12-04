package adoption.web;

import adoption.exception.AdoptionException;
import adoption.guide.CareGuide;
import adoption.guide.CostItem;
import adoption.model.Animal.AnimalType;

import java.util.List;

/* Feature 7: Responsible Ownership and Cost Guide. */
final class GuidePages {

    private final Services s;

    GuidePages(Services services) {
        this.s = services;
    }

    void register(WebApp app) {
        app.get("/guide", this::show);
    }

    private static String money(double v) {
        return String.format("PHP %,.0f", v);
    }

    private void show(Ctx c) throws Exception {
        AnimalType type = AnimalPages.enumOf(AnimalType.class, c.get("type"));
        if (type == null) {
            type = AnimalType.DOG;
        }
        int years = Math.max(1, Math.min(30, c.getInt("years", 1)));
        CareGuide g;
        try {
            g = s.guides.getGuide(type);
        } catch (AdoptionException e) {
            c.redirectError("/", e.getMessage());
            return;
        }

        StringBuilder b = new StringBuilder();
        b.append(View.seg(new String[][]{
                {"/guide?type=DOG&years=" + years, "Dog", "DOG"},
                {"/guide?type=CAT&years=" + years, "Cat", "CAT"}}, type.name()));

        for (String p : g.getIntroduction()) {
            b.append("<p class=\"m intro\">").append(View.esc(p)).append("</p>");
        }

        // costs
        b.append("<div class=\"coststats\">");
        if (g.hasInitialCosts()) {
            b.append(stat("Initial setup", money(g.getInitialMin()) + " - " + money(g.getInitialMax()) + (g.hasOpenEndedInitialCost() ? "+" : ""), false));
        }
        b.append(stat("Monthly", money(g.getMonthlyMin()) + " - " + money(g.getMonthlyMax()), false));
        b.append(stat(years + (years == 1 ? " year" : " years") + " of monthly costs", money(g.getProjectedMin(years)) + " - " + money(g.getProjectedMax(years)), true));
        b.append("</div>");
        b.append("<div class=\"card pad20 col g12\"><h2 class=\"h3\">Estimated costs</h2><div class=\"sm\">").append(View.esc(g.getCostBasis())).append("</div>");
        b.append("<form class=\"yearsform\" method=\"get\" action=\"/guide\"><input type=\"hidden\" name=\"type\" value=\"").append(type.name()).append("\">")
                .append("<label class=\"lbl\" for=\"years\">Years of care</label>")
                .append("<input class=\"input\" id=\"years\" type=\"number\" name=\"years\" min=\"1\" max=\"30\" value=\"").append(years)
                .append("\"><button class=\"btn btn-s btn-sm\" type=\"submit\">Calculate years</button></form></div>");
        b.append("<div class=\"toolbar\"><h2 class=\"h3\">Guide sections</h2><button class=\"btn btn-s btn-sm\" type=\"button\" data-toggle-all>Collapse all</button></div>");
        b.append("<div class=\"cards2\">");
        b.append(costTable("Cost breakdown", g.getCostItems()));
        b.append(costTable("Veterinary services", g.getVetServices()));
        b.append("<p class=\"hint\">").append(View.esc(g.getVetPriceNote())).append("</p>");
        b.append(list("Essential supplies", g.getEssentialSupplies()));
        b.append(list("Notes on the costs", g.getCostNotes()));
        for (CareGuide.Section section : g.getGeneralSections()) {
            b.append(list(section.getTitle(), section.getTips()));
        }
        b.append(list("Local government (LGU) services", g.getLguServices()));
        b.append(list("Affordable care", g.getAffordableCareNotes()));
        b.append("</div>");
        b.append("<p class=\"m\">").append(View.esc(g.getConclusion())).append("</p>");

        c.html(View.page(c, "Care and costs", "Care and cost guide", null, "guide", b.toString()));
    }

    private String stat(String label, String value, boolean highlight) {
        return "<div class=\"cstat" + (highlight ? " hi" : "") + "\"><span>" + View.esc(label) + "</span><b>" + View.esc(value) + "</b></div>";
    }

    private String costTable(String title, List<CostItem> items) {
        StringBuilder t = new StringBuilder("<details class=\"fold\" open><summary>").append(View.esc(title))
                .append("</summary><div class=\"fb\"><table class=\"table\">");
        for (CostItem item : items) {
            t.append("<tr><td>").append(View.esc(item.getName())).append("<div class=\"sm\">").append(View.esc(item.getFrequency()))
                    .append("</div></td><td>").append(View.esc(item.getRangeText())).append("</td></tr>");
        }
        return t.append("</table></div></details>").toString();
    }

    private String list(String title, String[] items) {
        StringBuilder l = new StringBuilder("<details class=\"fold\" open><summary>").append(View.esc(title))
                .append("</summary><div class=\"fb\"><ul class=\"list\">");
        for (String item : items) {
            l.append("<li>").append(View.esc(item)).append("</li>");
        }
        return l.append("</ul></div></details>").toString();
    }
}
