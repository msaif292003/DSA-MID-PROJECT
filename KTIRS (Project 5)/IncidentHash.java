import java.util.HashSet;

public class IncidentHash {
    HashSet<Integer> ids = new HashSet<>();

    public boolean isDuplicate(TrafficIncident incident) { return ids.contains(incident.id); }
    public void addIncident(TrafficIncident incident) { ids.add(incident.id); }
    public void removeIncident(TrafficIncident incident) { ids.remove(incident.id); }
}
