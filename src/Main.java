import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;


public class Main {
    public static void main(String[] args) {
        Studio studio = new Studio();
        Photo p1 = new Photo(1, Set.of("beach", "pool"), 30.0444f, 31.2357f, LocalDate.of(2026, 5, 1));
        Photo p2 = new Photo(2, Set.of("city", "night"), 30.0500f, 31.2400f, LocalDate.of(2026, 5, 2));
        Photo p3 = new Photo(3, Set.of("food", "restaurant","cafe"), 30.0600f, 31.2500f, LocalDate.of(2026, 5, 3));
        Photo p4 = new Photo(4, Set.of("park", "nature"), 30.0700f, 31.2600f, LocalDate.of(2026, 5, 4));
        Photo p5 = new Photo(5, Set.of("museum", "history"), 30.0800f, 31.2700f, LocalDate.of(2026, 5, 5));
        Photo p6 = new Photo(6, Set.of("car", "road", "beach"), 30.0900f, 31.2800f, LocalDate.of(2026, 5, 6));
        Photo p7 = new Photo(7, Set.of("coffee", "cafe"), 30.1000f, 31.2900f, LocalDate.of(2026, 5, 7));
        Photo p8 = new Photo(8, Set.of("work", "office"), 30.1100f, 31.3000f, LocalDate.of(2026, 5, 8));
        Photo p9 = new Photo(9, Set.of("gym", "fitness"), 30.1200f, 31.3100f, LocalDate.of(2026, 5, 9));
        Photo p10 = new Photo(10, Set.of("travel", "airport"), 30.1300f, 31.3200f, LocalDate.of(2026, 5, 10));

        studio.uploadPhoto(p1);
        studio.uploadPhoto(p2);
        studio.uploadPhoto(p3);
        studio.uploadPhoto(p4);
        studio.uploadPhoto(p5);
        studio.uploadPhoto(p6);
        studio.uploadPhoto(p7);
        studio.uploadPhoto(p8);
        studio.uploadPhoto(p9);
        studio.uploadPhoto(p10);


        ArrayList<Photo> searchResult = new ArrayList<>();


        System.out.println("\nSearching for photo by single tag : beach");
        searchResult = studio.searchByTag("beach");
        for (Photo photo : searchResult) {
            studio.displayPhoto(photo);
        }


        System.out.println("\nSearching for photo by many tags : beach , cafe");
        ArrayList<String> tags = new ArrayList<>();
        tags.add("beach");
        tags.add("cafe");
        searchResult = studio.searchByTags(tags);
        for (Photo photo : searchResult) {
            studio.displayPhoto(photo);
        }


        System.out.println("Searching for photo with location");
        searchResult = studio.searchByLocation(30.0444, 31.2357, 5.0);

        for (Photo p : searchResult) {
            studio.displayPhoto(p);
        }
    }
}