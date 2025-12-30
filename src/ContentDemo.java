import java.util.ArrayList;
public class ContentDemo {
    public static void main(String[] args) {
        ArrayList<ContentItem> items = new ArrayList<>();
        items.add(new VideoLecture("Java Basics", 2023, 90, "HD"));
        items.add(new VideoLecture("OOP Concepts", 2022, 120, "4K"));
        items.add(new PodcastEpisode("Tech Talk", 2024, 45, "Alice"));
        items.add(new PodcastEpisode("Code Life", 2021, 60, "Bob"));
        int currentYear = java.time.Year.now().getValue();
        for (ContentItem item : items) {
            System.out.println(item.toString() + " | licenseCost=" + item.getLicenseCost(currentYear));
            if (item instanceof Downloadable) {
                Downloadable d = (Downloadable) item;
                d.download();
                System.out.println("Max downloads per day: " + d.getMaxDownloadsPerDay());
            }
        }
    }
}
