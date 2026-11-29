package adoption.web;

import adoption.model.User;

import java.security.SecureRandom;
import java.util.Base64;

/* One browser visit. Kept in memory by WebApp; removed on logout. */
final class Session {

    private static final SecureRandom RANDOM = new SecureRandom();

    final String id;
    final String csrf;
    private User user;
    private String flash;
    private boolean flashBad;

    Session() {
        this.id = token();
        this.csrf = token();
    }

    private static String token() {
        byte[] bytes = new byte[24];
        RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    User getUser() {
        return user;
    }

    void setUser(User user) {
        this.user = user;
    }

    void setFlash(String message, boolean bad) {
        this.flash = message;
        this.flashBad = bad;
    }

    /* Messages are shown once, then cleared. */
    String takeFlash() {
        String message = flash;
        flash = null;
        return message;
    }

    boolean isFlashBad() {
        return flashBad;
    }
}
