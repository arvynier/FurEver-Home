package adoption.model;

import adoption.utility.PasswordHasher;

public class User extends Person {
    public static final int unsavedID = 0;

    private final int id;
    private final String passwordSalt;
    private final String passwordHash;
    private String profilePicturePath;

    // Public-profile settings. All are optional and private (hidden) by default.
    private final String bio;
    private final String instagram;
    private final String facebook;
    private final String publicLocation;
    private final boolean showLocation;
    private final boolean showMobile;

    /* Original constructor: an account with an empty, fully private public profile. */
    public User(int id, String firstName, String lastName, String email, String mobileNumber, int age, String address, String profilePicturePath, String passwordSalt, String passwordHash) {
        this(id, firstName, lastName, email, mobileNumber, age, address, profilePicturePath, passwordSalt, passwordHash,
                "", "", "", "", false, false);
    }

    public User(int id, String firstName, String lastName, String email, String mobileNumber, int age, String address, String profilePicturePath, String passwordSalt, String passwordHash,
                String bio, String instagram, String facebook, String publicLocation, boolean showLocation, boolean showMobile) {
        super(firstName, lastName, email, mobileNumber, age, address);
        this.id = id;
        this.passwordSalt = passwordSalt;
        this.passwordHash = passwordHash;
        setProfilePicturePath(profilePicturePath);
        this.bio = clean(bio);
        this.instagram = clean(instagram);
        this.facebook = clean(facebook);
        this.publicLocation = clean(publicLocation);
        this.showLocation = showLocation;
        this.showMobile = showMobile;
    }

    private static String clean(String value) {
        return value == null ? "" : value.trim();
    }

    public int getID() {
        return id;
    }

    public User withID(int newID) {
        return new User(newID, getFirstName(), getLastName(), getEmail(), getMobileNumber(),
                getAge(), getAddress(), profilePicturePath, passwordSalt, passwordHash,
                bio, instagram, facebook, publicLocation, showLocation, showMobile);
    }

    public User withProfile(String firstName, String lastName, String mobileNumber, int age, String address, String profilePicturePath) {
        return new User(id, firstName, lastName, getEmail(), mobileNumber, age, address, profilePicturePath, passwordSalt, passwordHash,
                bio, instagram, facebook, publicLocation, showLocation, showMobile);
    }

    /* Same account with new public-profile settings. Everything else is kept. */
    public User withPublicProfile(String bio, String instagram, String facebook, String publicLocation, boolean showLocation, boolean showMobile) {
        return new User(id, getFirstName(), getLastName(), getEmail(), getMobileNumber(), getAge(), getAddress(),
                profilePicturePath, passwordSalt, passwordHash,
                bio, instagram, facebook, publicLocation, showLocation, showMobile);
    }

    public String getBio()            { return bio; }
    public String getInstagram()      { return instagram; }
    public String getFacebook()       { return facebook; }
    public String getPublicLocation() { return publicLocation; }
    public boolean isShowLocation()   { return showLocation; }
    public boolean isShowMobile()     { return showMobile; }

    public String getProfilePicturePath() {
        return profilePicturePath;
    }

    /* Null when no profile picture is provided. */
    public void setProfilePicturePath(String path) {
        this.profilePicturePath = (path == null || path.isBlank()) ? null : path.trim();
    }

    public boolean hasProfilePicture() {
        return profilePicturePath != null;
    }

    public boolean verifyPassword(String rawPassword) {
        return PasswordHasher.matches(rawPassword, passwordSalt, passwordHash);
    }

    public String getPasswordSalt() {
        return passwordSalt;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    @Override
    public String getRole() {
        return "Adopter and Animal Poster";
    }
}