// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;
// import java.util.List;
// import java.util.ArrayList;
// import java.util.LinkedList;

// public class MainGUI extends JFrame {
//     private IncidentQueue queue = new IncidentQueue();
//     private IncidentStack undoStack = new IncidentStack();
//     private UrgentIncidentQueue urgentQueue = new UrgentIncidentQueue();
//     private IncidentHash hash = new IncidentHash();
//     private int nextId = 1;

//     private DefaultTableModel tableModel;
//     private JTable table;

//     private JTextField locationField, descriptionField;
//     private JComboBox<String> severityBox;

//     public MainGUI() {
//         setTitle("Karachi Traffic Incident Recording System");
//         setSize(950, 600);
//         setLocationRelativeTo(null);
//         setDefaultCloseOperation(EXIT_ON_CLOSE);
//         setLayout(new BorderLayout());

//         // Top Panel
//         JPanel topPanel = new JPanel();
//         topPanel.setBackground(new Color(30,30,30));
//         topPanel.setLayout(new FlowLayout(FlowLayout.LEFT,10,10));

//         locationField = new JTextField(10);
//         descriptionField = new JTextField(15);
//         severityBox = new JComboBox<>(new String[]{"1-Low","2","3","4","5-Critical"});

//         JButton addButton = new JButton("Add Incident");
//         JButton undoButton = new JButton("Undo Last");
//         JButton processButton = new JButton("Process Next");
//         JButton sortButton = new JButton("Sort by Severity");

//         addButton.setBackground(new Color(50,150,250)); addButton.setForeground(Color.white);
//         undoButton.setBackground(new Color(250,50,50)); undoButton.setForeground(Color.white);
//         processButton.setBackground(new Color(50,200,100)); processButton.setForeground(Color.white);
//         sortButton.setBackground(new Color(200,200,50)); sortButton.setForeground(Color.black);

//         topPanel.add(new JLabel("Location:")); topPanel.add(locationField);
//         topPanel.add(new JLabel("Description:")); topPanel.add(descriptionField);
//         topPanel.add(new JLabel("Severity:")); topPanel.add(severityBox);
//         topPanel.add(addButton); topPanel.add(undoButton);
//         topPanel.add(processButton); topPanel.add(sortButton);

//         add(topPanel, BorderLayout.NORTH);

//         // Table
//         tableModel = new DefaultTableModel(new Object[]{"ID","Location","Description","Severity","Timestamp"},0);
//         table = new JTable(tableModel){
//             public Component prepareRenderer(javax.swing.table.TableCellRenderer renderer, int row, int column){
//                 Component comp = super.prepareRenderer(renderer,row,column);
//                 int sev = Integer.parseInt(getValueAt(row,3).toString());
//                 if(sev>=4) comp.setBackground(new Color(255,102,102));
//                 else if(sev==3) comp.setBackground(new Color(255,178,102));
//                 else comp.setBackground(new Color(204,255,204));
//                 return comp;
//             }
//         };
//         table.setRowHeight(25);
//         table.setFillsViewportHeight(true);
//         add(new JScrollPane(table), BorderLayout.CENTER);

//         // Button Actions
//         addButton.addActionListener(e->addIncident());
//         undoButton.addActionListener(e->undoIncident());
//         processButton.addActionListener(e->processIncident());
//         sortButton.addActionListener(e->sortBySeverity());
//     }

//     private void addIncident(){
//         String loc = locationField.getText().trim();
//         String desc = descriptionField.getText().trim();
//         int sev = severityBox.getSelectedIndex()+1;
//         if(loc.isEmpty() || desc.isEmpty()){ JOptionPane.showMessageDialog(this,"Location and Description required!"); return; }

//         TrafficIncident t = new TrafficIncident(nextId, loc, desc, sev);
//         if(hash.isDuplicate(t)){ JOptionPane.showMessageDialog(this,"Duplicate ID!"); return; }

//         queue.enqueue(t); undoStack.push(t); urgentQueue.addIncident(t); hash.addIncident(t);
//         nextId++;
//         locationField.setText(""); descriptionField.setText("");
//         refreshTable();
//     }

//     private void undoIncident(){
//         if(undoStack.isEmpty()){ JOptionPane.showMessageDialog(this,"Nothing to undo!"); return; }
//         TrafficIncident last = undoStack.pop();
//         queue.queue.remove(last); urgentQueue.pq.remove(last); hash.removeIncident(last);
//         refreshTable();
//     }

//     private void processIncident(){
//         if(queue.isEmpty()){ JOptionPane.showMessageDialog(this,"No incidents!"); return; }
//         TrafficIncident t = queue.dequeue();
//         urgentQueue.pq.remove(t); hash.removeIncident(t); undoStack.stack.remove(t);
//         JOptionPane.showMessageDialog(this,"Processed Incident ID: "+t.id);
//         refreshTable();
//     }

//     private void sortBySeverity(){
//         List<TrafficIncident> list = new ArrayList<>(queue.getAll());
//         list.sort((a,b)->b.severity - a.severity);
//         queue.queue = new LinkedList<>(list);
//         refreshTable();
//     }

//     private void refreshTable(){
//         tableModel.setRowCount(0);
//         for(TrafficIncident t: queue.getAll())
//             tableModel.addRow(new Object[]{t.id,t.location,t.description,t.severity,t.timestamp});
//     }

//     public static void main(String[] args){
//         SwingUtilities.invokeLater(()->new MainGUI().setVisible(true));
//     }
// }



import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;

// Make sure you have the modular files: TrafficIncident.java, IncidentQueue.java, IncidentStack.java, UrgentIncidentQueue.java, IncidentHash.java

public class MainGUI extends JFrame {
    private IncidentQueue queue = new IncidentQueue();
    private IncidentStack undoStack = new IncidentStack();
    private UrgentIncidentQueue urgentQueue = new UrgentIncidentQueue();
    private IncidentHash hash = new IncidentHash();
    private int nextId = 1;

    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField locationField, descriptionField;
    private JComboBox<String> severityBox;

    public MainGUI() {
        setTitle("Karachi Traffic Incident Recording System");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ----- Top Panel -----
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(30, 30, 30));
        topPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));

        locationField = new JTextField(10);
        descriptionField = new JTextField(15);
        severityBox = new JComboBox<>(new String[]{"1-Low", "2", "3", "4", "5-Critical"});

        JButton addButton = new JButton("Add Incident");
        JButton undoButton = new JButton("Undo Last");
        JButton processButton = new JButton("Process Next");
        JButton sortButton = new JButton("Sort by Severity");

        addButton.setBackground(new Color(50, 150, 250)); addButton.setForeground(Color.white);
        undoButton.setBackground(new Color(250, 50, 50)); undoButton.setForeground(Color.white);
        processButton.setBackground(new Color(50, 200, 100)); processButton.setForeground(Color.white);
        sortButton.setBackground(new Color(200, 200, 50)); sortButton.setForeground(Color.black);

        topPanel.add(new JLabel("Location:")); topPanel.add(locationField);
        topPanel.add(new JLabel("Description:")); topPanel.add(descriptionField);
        topPanel.add(new JLabel("Severity:")); topPanel.add(severityBox);

        // ----- Button Panel to ensure all buttons are visible -----
        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 0));
        buttonPanel.add(addButton);
        buttonPanel.add(undoButton);
        buttonPanel.add(processButton);
        buttonPanel.add(sortButton);
        topPanel.add(buttonPanel);

        add(topPanel, BorderLayout.NORTH);

        // ----- Table -----
        tableModel = new DefaultTableModel(new Object[]{"ID", "Location", "Description", "Severity", "Timestamp"}, 0);
        table = new JTable(tableModel) {
            public Component prepareRenderer(javax.swing.table.TableCellRenderer renderer, int row, int column) {
                Component comp = super.prepareRenderer(renderer, row, column);
                int sev = Integer.parseInt(getValueAt(row, 3).toString());
                if (sev >= 4) comp.setBackground(new Color(255, 102, 102));
                else if (sev == 3) comp.setBackground(new Color(255, 178, 102));
                else comp.setBackground(new Color(204, 255, 204));
                return comp;
            }
        };
        table.setRowHeight(25);
        table.setFillsViewportHeight(true);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ----- Button Actions -----
        addButton.addActionListener(e -> addIncident());
        undoButton.addActionListener(e -> undoIncident());
        processButton.addActionListener(e -> processIncident());
        sortButton.addActionListener(e -> sortBySeverity());
    }

    // ----- Methods -----
    private void addIncident() {
        String loc = locationField.getText().trim();
        String desc = descriptionField.getText().trim();
        int sev = severityBox.getSelectedIndex() + 1;

        if (loc.isEmpty() || desc.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Location and Description required!");
            return;
        }

        TrafficIncident t = new TrafficIncident(nextId, loc, desc, sev);
        if (hash.isDuplicate(t)) {
            JOptionPane.showMessageDialog(this, "Duplicate ID!");
            return;
        }

        queue.enqueue(t);
        undoStack.push(t);
        urgentQueue.addIncident(t);
        hash.addIncident(t);
        nextId++;

        locationField.setText("");
        descriptionField.setText("");
        refreshTable();
    }

    private void undoIncident() {
        if (undoStack.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nothing to undo!");
            return;
        }
        TrafficIncident last = undoStack.pop();
        queue.queue.remove(last);
        urgentQueue.pq.remove(last);
        hash.removeIncident(last);
        refreshTable();
    }

    private void processIncident() {
        if (queue.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No incidents!");
            return;
        }
        TrafficIncident t = queue.dequeue();
        urgentQueue.pq.remove(t);
        hash.removeIncident(t);
        undoStack.stack.remove(t);
        JOptionPane.showMessageDialog(this, "Processed Incident ID: " + t.id);
        refreshTable();
    }

    private void sortBySeverity() {
        List<TrafficIncident> list = new ArrayList<>(queue.getAll());
        list.sort((a, b) -> b.severity - a.severity);
        queue.queue = new LinkedList<>(list);
        refreshTable();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (TrafficIncident t : queue.getAll())
            tableModel.addRow(new Object[]{t.id, t.location, t.description, t.severity, t.timestamp});
    }

    // ----- Main -----
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGUI().setVisible(true));
    }
}
