import java.util.LinkedList;

public class IncidentQueue {
    LinkedList<TrafficIncident> queue = new LinkedList<>();

    public void enqueue(TrafficIncident incident) { queue.addLast(incident); }
    public TrafficIncident dequeue() { return queue.isEmpty() ? null : queue.removeFirst(); }
    public boolean isEmpty() { return queue.isEmpty(); }
    public LinkedList<TrafficIncident> getAll() { return queue; }
}
