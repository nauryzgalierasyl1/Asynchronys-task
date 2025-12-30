public class VideoLecture extends ContentItem implements Downloadable {
    private String quality;
    public VideoLecture(String title, int year, int durationMinutes, String quality) {
        super(title, year, durationMinutes);
        this.quality = quality;
    }
    public double getLicenseCost(int currentYear) {
        int age = getAge(currentYear);
        int ageFactor = age <= 2 ? 5 : 2;
        return 0.05 * durationMinutes + ageFactor;
    }
    public void download() {
        System.out.println("Downloading video in " + quality + "...");
    }
    public int getMaxDownloadsPerDay() {
        return 3;
    }
    public String toString() {
        return super.toString() + ", quality=" + quality;
    }
}
