public abstract class ContentItem {
    protected int id;
    protected static int idGen = 1;
    protected String title;
    protected int year;
    protected int durationMinutes;
    public ContentItem(String title, int year, int durationMinutes) {
        this.id = idGen++;
        setTitle(title);
        setYear(year);
        setDurationMinutes(durationMinutes);
    }
    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.title = title;
    }
    public void setYear(int year) {
        int currentYear = java.time.Year.now().getValue();
        if (year < 1990 || year > currentYear) {
            throw new IllegalArgumentException();
        }
        this.year = year;
    }
    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException();
        }
        this.durationMinutes = durationMinutes;
    }
    public int getAge(int currentYear) {
        return currentYear - year;
    }
    public abstract double getLicenseCost(int currentYear);

    public String toString() {
        return "id=" + id + ", title=" + title + ", year=" + year + ", duration=" + durationMinutes;
    }
}
