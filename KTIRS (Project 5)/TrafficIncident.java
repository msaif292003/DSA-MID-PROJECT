import java.text.SimpleDateFormat;
import java.util.Date;

public class TrafficIncident {
    int id;
    String location, description, timestamp;
    int severity;

    public TrafficIncident(int id, String location, String description, int severity) {
        this.id = id;
        this.location = location;
        this.description = description;
        this.severity = severity;
        this.timestamp = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());
    }

    public String toString() {
        return "ID:" + id + ", Loc:" + location + ", Desc:" + description + ", Sev:" + severity + ", Time:" + timestamp;
    }
}
