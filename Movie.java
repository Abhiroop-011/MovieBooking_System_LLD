public class Movie {
    private String id;
    private String title;
    private int durationInMins;
    private String language;

    public Movie(String id, String title, int durationInMins, String language) {
        this.id = id;
        this.title = title;
        this.durationInMins = durationInMins;
        this.language = language;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationInMins() {
        return durationInMins;
    }

    public void setDurationInMins(int durationInMins) {
        this.durationInMins = durationInMins;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}