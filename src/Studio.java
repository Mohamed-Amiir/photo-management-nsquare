import java.time.LocalDate;
import java.util.*;

public class Studio {
    private ArrayList<Photo> gallary;
    private Map<String, ArrayList<Photo>> tagIndex;
    Map<LocalDate, ArrayList<Photo>> dateIndex;
    private static final double EARTH_RADIUS_KM = 6371.0;

    public Studio() {
        this.gallary = new ArrayList<>();
        this.tagIndex = new HashMap<>();
        this.dateIndex = new HashMap<>();
    }


    private double haversine(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS_KM * c;
    }

    void uploadPhoto (Photo photo){
        gallary.add(photo);
        for (String tag : photo.tags) {
            tagIndex.computeIfAbsent(tag, k -> new ArrayList<>()).add(photo);
        }
        dateIndex.computeIfAbsent(photo.date, k -> new ArrayList<>()).add(photo);
    }

    ArrayList<Photo> searchByDate(LocalDate date){
        return dateIndex.getOrDefault(date, new ArrayList<>());
    }

    ArrayList<Photo> searchByTag(String tag){
        return tagIndex.getOrDefault(tag, new ArrayList<>());
    }

    ArrayList<Photo> searchByTags(ArrayList<String> tags){
        Set<Photo> result = new HashSet<>();

        for (String tag : tags) {
            result.addAll(tagIndex.getOrDefault(tag, new ArrayList<>()));
        }

        return new ArrayList<>(result);
    }

    ArrayList<Photo> searchByLocation(double lat, double lon, double radiusKm) {
        ArrayList<Photo> result = new ArrayList<>();

        for (Photo photo : this.gallary) {
            double distance = haversine(lat, lon, photo.lat, photo.lon);

            if (distance <= radiusKm) {
                result.add(photo);
            }
        }

        return result;
    }
    void displayPhoto(Photo photo) {
        if (photo == null) {
            System.out.println("Photo is null");
            return;
        }
        System.out.println();
        System.out.printf(
                "Photo ID: %d%nTags: %s%nDate: %s%nLocation: (lat: %.4f, lon: %.4f)%n",
                photo.id,
                String.join(", ", photo.tags),
                photo.date,
                photo.lat,
                photo.lon
        );
        System.out.println();
    }



}
