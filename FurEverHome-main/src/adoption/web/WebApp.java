package adoption.web;

import adoption.exception.AdoptionException;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* Receives every request, finds the session, checks login/CSRF and calls the right page. */
final class WebApp implements HttpHandler {

    interface Route {
        void handle(Ctx c) throws Exception;
    }

    private static final Set<String> PUBLIC = Set.of("/", "/login", "/register", "/css/furever.css", "/photo");
    private static final Object LOCK = new Object(); // the CSV files are not safe for two requests at once

    private final Map<String, Route> routes = new HashMap<>();
    private final Map<String, Session> sessions = new ConcurrentHashMap<>();

    void get(String path, Route route) {
        routes.put("GET " + path, route);
    }

    void post(String path, Route route) {
        routes.put("POST " + path, route);
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        Session session = findSession(exchange);
        Ctx c = new Ctx(exchange, session);
        try {
            synchronized (LOCK) {
                dispatch(c);
            }
        } catch (AdoptionException e) {
            fail(c, 400, "Something went wrong", e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            fail(c, 500, "Unexpected error", "Please go back and try again.");
        } finally {
            exchange.close();
        }
    }

    /* Front-end scripts (static/js). Only these exact file names are served, never a path from the request. */
    private static final Set<String> SCRIPTS = Set.of("main.js", "photo-viewer.js", "animal-filters.js",
            "image-preview.js", "form-validation.js", "navigation.js", "theme.js");
    private static final String[] SCRIPT_FOLDERS = {"FurEverHome-main/static/js", "static/js", "../static/js", "../FurEverHome-main/static/js"};

    private void serveScript(Ctx c) throws Exception {
        String name = c.path.substring("/js/".length());
        if (SCRIPTS.contains(name)) {
            for (String folder : SCRIPT_FOLDERS) {
                java.nio.file.Path file = java.nio.file.Path.of(folder, name);
                if (java.nio.file.Files.isRegularFile(file)) {
                    c.file(file, "application/javascript; charset=utf-8");
                    return;
                }
            }
        }
        fail(c, 404, "Page not found", "We could not find that file.");
    }

    private void dispatch(Ctx c) throws Exception {
        if (c.path.equals("/css/furever.css")) {
            c.text(200, "text/css; charset=utf-8", Styles.CSS);
            return;
        }
        if (c.path.equals("/photo")) {
            servePhoto(c);
            return;
        }
        if (c.path.startsWith("/js/")) {
            serveScript(c);
            return;
        }

        if (c.method.equals("POST") && !c.session.csrf.equals(c.get("_csrf"))) {
            c.redirectError("/", "Your session expired. Please try again.");
            return;
        }

        if (!PUBLIC.contains(c.path) && !c.loggedIn()) {
            c.redirectError("/login", "Please log in first.");
            return;
        }

        Route route = routes.get(c.method + " " + c.path);
        if (route == null) {
            fail(c, 404, "Page not found", "We could not find that page.");
            return;
        }
        route.handle(c);
        if (!c.isAnswered()) {
            fail(c, 500, "Unexpected error", "The page did not answer.");
        }
    }

    private void fail(Ctx c, int status, String title, String message) throws IOException {
        if (c.isAnswered()) {
            return;
        }
        String body = "<div class=\"confirm\"><h2 class=\"h2\">" + View.esc(title) + "</h2><p class=\"m\">"
                + View.esc(message) + "</p>" + View.link(c.loggedIn() ? "/" : "/login", "Go to home", "btn-p") + "</div>";
        String page = View.page(c, title, null, null, c.loggedIn() ? "home" : null, body);
        c.send(status, "text/html; charset=utf-8", page.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    // ------------------------------------------------------------ sessions

    private Session findSession(HttpExchange exchange) {
        String cookies = exchange.getRequestHeaders().getFirst("Cookie");
        if (cookies != null) {
            for (String piece : cookies.split(";")) {
                String p = piece.trim();
                if (p.startsWith("sid=")) {
                    Session existing = sessions.get(p.substring(4));
                    if (existing != null) {
                        return existing;
                    }
                }
            }
        }
        Session created = new Session();
        sessions.put(created.id, created);
        exchange.getResponseHeaders().add("Set-Cookie", "sid=" + created.id + "; Path=/; HttpOnly; SameSite=Lax");
        return created;
    }

    void endSession(Session session) {
        sessions.remove(session.id);
    }

    // ------------------------------------------------------------ photos

    /* Only files inside the uploads folder can be opened. */
    private void servePhoto(Ctx c) throws IOException {
        String requested = c.get("p");
        Path file = Path.of(requested).normalize();
        boolean inside = file.getNameCount() >= 2 && file.getName(0).toString().equals("uploads") && !file.isAbsolute();
        if (!inside || !Files.isRegularFile(file)) {
            c.send(404, "text/plain", "Not found".getBytes());
            return;
        }
        String name = file.getFileName().toString().toLowerCase();
        String type = name.endsWith(".png") ? "image/png" : "image/jpeg";
        c.file(file, type);
    }
}
