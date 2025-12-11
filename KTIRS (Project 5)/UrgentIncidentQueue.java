import java.util.*;

public class UrgentIncidentQueue {
    PriorityQueue<TrafficIncident> pq = new PriorityQueue<>(Comparator.comparingInt(i -> -i.severity));

    public void addIncident(TrafficIncident incident) { pq.add(incident); }
    public TrafficIncident getNextUrgent() { return pq.poll(); }
    public List<TrafficIncident> getAll() { return new ArrayList<>(pq); }
}
