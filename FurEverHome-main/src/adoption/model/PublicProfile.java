package adoption.model;

/*
 * The only view of a User that other people may see.
 * It is built from a User but copies just the public fields, so private data
 * (email, password hash, exact address, age) can never reach a public page.
 */
public class PublicProfile {
    private final int userID;
    private final String displayName;
    private final String initials;
    private final String picturePath;
    private final String bio;
    private final String instagram;
    private final String facebook;
    private final String location;
    private final String mobile;

    public PublicProfile(User user) {
        this.userID = user.getID();
        this.displayName = user.getFullName();
        this.initials = initialsOf(user);
        this.picturePath = user.getProfilePicturePath();
        this.bio = user.getBio();
        this.instagram = user.getInstagram();
        this.facebook = user.getFacebook();
        // Hidden unless the user switched it on AND filled it in.
        this.location = (user.isShowLocation() && !user.getPublicLocation().isBlank()) ? user.getPublicLocation() : "";
        this.mobile = user.isShowMobile() ? user.getMobileNumber() : "";
    }

    private static String initialsOf(User u) {
        String f = u.getFirstName().isBlank() ? "?" : u.getFirstName().substring(0, 1);
        String l = u.getLastName().isBlank() ? "" : u.getLastName().substring(0, 1);
        return (f + l).toUpperCase();
    }

    public int getUserID()          { return userID; }
    public String getDisplayName()  { return displayName; }
    public String getInitials()     { return initials; }
    public String getPicturePath()  { return picturePath; }
    public String getBio()          { return bio; }
    public String getInstagram()    { return instagram; }
    public String getFacebook()     { return facebook; }
    public String getLocation()     { return location; }
    public String getMobile()       { return mobile; }

    public boolean hasPicture()  { return picturePath != null; }
    public boolean hasBio()      { return !bio.isBlank(); }
    public boolean hasLocation() { return !location.isBlank(); }
    public boolean hasMobile()   { return !mobile.isBlank(); }
}
