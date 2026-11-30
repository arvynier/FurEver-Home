package adoption.model;

public class AnimalProfile {
    private final Animal animal;
    private final String posterName;
    private final String posterMobileNumber;
    private final String posterEmail;
    private final int posterID;
    private final String posterPicturePath;
    private final String posterInitials;

    public AnimalProfile(Animal animal, User poster) {
        this.animal = animal;
        this.posterName = poster.getFullName();
        this.posterMobileNumber = poster.getMobileNumber();
        this.posterEmail = poster.getEmail();
        this.posterID = poster.getID();
        this.posterPicturePath = poster.getProfilePicturePath();
        String f = poster.getFirstName().isBlank() ? "?" : poster.getFirstName().substring(0, 1);
        String l = poster.getLastName().isBlank() ? "" : poster.getLastName().substring(0, 1);
        this.posterInitials = (f + l).toUpperCase();
    }

    public Animal getAnimal()           { return animal; }
    public String getPosterName()       { return posterName; }
    public String getPosterMobile()     { return posterMobileNumber; }
    public String getPosterEmail()      { return posterEmail; }
    public int getPosterID()            { return posterID; }
    public String getPosterPicturePath() { return posterPicturePath; }
    public String getPosterInitials()   { return posterInitials; }
}
