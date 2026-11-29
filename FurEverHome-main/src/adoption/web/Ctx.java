package adoption.web;

import adoption.model.User;

import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* Everything about one request: its inputs, the logged-in user, and how to answer. */
final class Ctx {

    private static final int MAX_BODY = 80 * 1024 * 1024;

    final HttpExchange exchange;
    final String method;
    final String path;
    final Session session;

    private final Map<String, List<String>> params = new HashMap<>();
    private final List<Multipart.Part> files = new ArrayList<>();
    private boolean answered;

    Ctx(HttpExchange exchange, Session session) throws IOException {
        this.exchange = exchange;
        this.session = session;
        this.method = exchange.getRequestMethod();
        this.path = exchange.getRequestURI().getPath();

        readForm(exchange.getRequestURI().getRawQuery());
        if (method.equals("POST")) {
            readBody();
        }
    }

    private void readBody() throws IOException {
        String type = exchange.getRequestHeaders().getFirst("Content-Type");
        byte[] body;
        try (InputStream in = exchange.getRequestBody()) {
            body = in.readNBytes(MAX_BODY);
        }
        if (type != null && type.toLowerCase().startsWith("multipart/form-data")) {
            String boundary = Multipart.boundaryOf(type);
            if (boundary != null) {
                for (Multipart.Part part : Multipart.parse(body, boundary)) {
                    if (part.isFile()) {
                        files.add(part);
                    } else {
                        add(part.name, new String(part.data, StandardCharsets.UTF_8));
                    }
                }
            }
        } else {
            readForm(new String(body, StandardCharsets.UTF_8));
        }
    }

    private void readForm(String raw) {
        if (raw == null || raw.isEmpty()) {
            return;
        }
        for (String pair : raw.split("&")) {
            if (pair.isEmpty()) {
                continue;
            }
            int eq = pair.indexOf('=');
            String key = eq < 0 ? pair : pair.substring(0, eq);
            String value = eq < 0 ? "" : pair.substring(eq + 1);
            add(URLDecoder.decode(key, StandardCharsets.UTF_8),
                    URLDecoder.decode(value, StandardCharsets.UTF_8));
        }
    }

    private void add(String key, String value) {
        params.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
    }

    // ------------------------------------------------------------ inputs

    /* First value of a field, trimmed. Empty text if missing. */
    String get(String key) {
        List<String> values = params.get(key);
        return values == null || values.isEmpty() ? "" : values.get(0).trim();
    }

    boolean has(String key) {
        return params.containsKey(key);
    }

    boolean checked(String key) {
        return has(key) && !get(key).equals("false");
    }

    /* Whole number from a field, or fallback when blank or not a number. */
    int getInt(String key, int fallback) {
        try {
            return Integer.parseInt(get(key));
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    /* Uploaded files for one field name (empty uploads are skipped). */
    List<Multipart.Part> filesOf(String key) {
        List<Multipart.Part> result = new ArrayList<>();
        for (Multipart.Part part : files) {
            if (part.name.equals(key) && part.fileName != null
                    && !part.fileName.isBlank() && part.data.length > 0) {
                result.add(part);
            }
        }
        return result;
    }

    Map<String, String> asValues() {
        Map<String, String> values = new HashMap<>();
        for (String key : params.keySet()) {
            values.put(key, get(key));
        }
        return values;
    }

    // ------------------------------------------------------------ user

    User user() {
        return session.getUser();
    }

    boolean loggedIn() {
        return session.getUser() != null;
    }

    // ------------------------------------------------------------ answers

    boolean isAnswered() {
        return answered;
    }

    void html(String page) throws IOException {
        send(200, "text/html; charset=utf-8", page.getBytes(StandardCharsets.UTF_8));
    }

    void text(int status, String type, String body) throws IOException {
        send(status, type, body.getBytes(StandardCharsets.UTF_8));
    }

    void file(Path file, String type) throws IOException {
        send(200, type, Files.readAllBytes(file));
    }

    void redirect(String location) throws IOException {
        exchange.getResponseHeaders().set("Location", location);
        send(303, "text/plain", new byte[0]);
    }

    /* Redirect and show a message on the next page. */
    void redirect(String location, String message) throws IOException {
        session.setFlash(message, false);
        redirect(location);
    }

    void redirectError(String location, String message) throws IOException {
        session.setFlash(message, true);
        redirect(location);
    }

    void send(int status, String type, byte[] data) throws IOException {
        answered = true;
        exchange.getResponseHeaders().set("Content-Type", type);
        exchange.getResponseHeaders().set("Cache-Control", "no-store");
        exchange.sendResponseHeaders(status, data.length == 0 ? -1 : data.length);
        if (data.length > 0) {
            try (OutputStream out = exchange.getResponseBody()) {
                out.write(data);
            }
        } else {
            exchange.getResponseBody().close();
        }
    }

    static String urlEncode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}
