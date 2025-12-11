import java.util.Stack;

public class IncidentStack {
    Stack<TrafficIncident> stack = new Stack<>();

    public void push(TrafficIncident incident) { stack.push(incident); }
    public TrafficIncident pop() { return stack.isEmpty() ? null : stack.pop(); }
    public boolean isEmpty() { return stack.isEmpty(); }
}
