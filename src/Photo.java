import java.time.LocalDate;
import java.util.Set;

public class Photo {
    public int id;
    Set<String> tags;
    public double lat;
    public double lon;
    public LocalDate date;

    Photo(int id, Set<String> tags, double lat, double lon, LocalDate date){
        this.id = id;
        this.tags = tags;
        this.lat = lat;
        this.lon = lon;
        this.date = date;
    }
}
