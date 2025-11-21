package gui;

import model.Task;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel for adding and managing tasks
 */
public class TaskInputPanel extends JPanel {
    private JTextField taskNameField;
    private JSpinner arrivalTimeSpinner;
    private JSpinner burstTimeSpinner;
    private JSpinner prioritySpinner;
    private JButton addButton;
    private JButton removeButton;
    private JButton clearAllButton;
    private JButton loadSampleButton;
    private JTable taskTable;
    private DefaultTableModel tableModel;
    private ArrayList<Task> tasks;
    private int taskCounter;
    
    public TaskInputPanel() {
        tasks = new ArrayList<>();
        taskCounter = 1;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createTitledBorder("Task Input"));
        
        // Input panel
        JPanel inputPanel = createInputPanel();
        
        // Table panel
        JPanel tablePanel = createTablePanel();
        
        // Add to main panel
        add(inputPanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);
    }
    
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Task Name
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Task Name:"), gbc);
        
        gbc.gridx = 1;
        taskNameField = new JTextField("P" + taskCounter, 10);
        panel.add(taskNameField, gbc);
        
        // Arrival Time
        gbc.gridx = 2;
        panel.add(new JLabel("Arrival Time:"), gbc);
        
        gbc.gridx = 3;
        arrivalTimeSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 1000, 1));
        panel.add(arrivalTimeSpinner, gbc);
        
        // Burst Time
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Burst Time:"), gbc);
        
        gbc.gridx = 1;
        burstTimeSpinner = new JSpinner(new SpinnerNumberModel(5, 1, 100, 1));
        panel.add(burstTimeSpinner, gbc);
        
        // Priority
        gbc.gridx = 2;
        panel.add(new JLabel("Priority:"), gbc);
        
        gbc.gridx = 3;
        prioritySpinner = new JSpinner(new SpinnerNumberModel(5, 1, 10, 1));
        panel.add(prioritySpinner, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        addButton = new JButton("Add Task");
        addButton.addActionListener(e -> addTask());
        
        removeButton = new JButton("Remove Selected");
        removeButton.addActionListener(e -> removeSelectedTask());
        
        clearAllButton = new JButton("Clear All");
        clearAllButton.addActionListener(e -> clearAllTasks());
        
        loadSampleButton = new JButton("Load Sample");
        loadSampleButton.addActionListener(e -> loadSampleTasks());
        
        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(clearAllButton);
        buttonPanel.add(loadSampleButton);
        
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 4;
        panel.add(buttonPanel, gbc);
        
        return panel;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String[] columnNames = {"Task ID", "Task Name", "Arrival Time", "Burst Time", "Priority"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        taskTable = new JTable(tableModel);
        taskTable.setFont(new Font("Monospaced", Font.PLAIN, 12));
        taskTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 11));
        taskTable.setRowHeight(25);
        taskTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(taskTable);
        scrollPane.setPreferredSize(new Dimension(0, 200));
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void addTask() {
        String taskName = taskNameField.getText().trim();
        if (taskName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a task name!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int arrivalTime = (Integer) arrivalTimeSpinner.getValue();
        int burstTime = (Integer) burstTimeSpinner.getValue();
        int priority = (Integer) prioritySpinner.getValue();
        
        String taskId = "T" + taskCounter;
        Task task = new Task(taskId, taskName, arrivalTime, burstTime, priority);
        tasks.add(task);
        
        // Add to table
        Object[] row = {taskId, taskName, arrivalTime, burstTime, priority};
        tableModel.addRow(row);
        
        // Update counter and reset name field
        taskCounter++;
        taskNameField.setText("P" + taskCounter);
        
        // Reset spinners to default
        arrivalTimeSpinner.setValue(0);
        burstTimeSpinner.setValue(5);
        prioritySpinner.setValue(5);
    }
    
    private void removeSelectedTask() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow >= 0) {
            tasks.remove(selectedRow);
            tableModel.removeRow(selectedRow);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a task to remove!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearAllTasks() {
        tasks.clear();
        tableModel.setRowCount(0);
        taskCounter = 1;
        taskNameField.setText("P" + taskCounter);
    }
    
    private void loadSampleTasks() {
        clearAllTasks();
        
        // Sample task set
        addSampleTask("P1", 0, 8, 3);
        addSampleTask("P2", 1, 4, 1);
        addSampleTask("P3", 2, 9, 4);
        addSampleTask("P4", 3, 5, 2);
        addSampleTask("P5", 4, 3, 5);
        
        JOptionPane.showMessageDialog(this, "Sample tasks loaded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void addSampleTask(String name, int arrival, int burst, int priority) {
        String taskId = "T" + taskCounter;
        Task task = new Task(taskId, name, arrival, burst, priority);
        tasks.add(task);
        
        Object[] row = {taskId, name, arrival, burst, priority};
        tableModel.addRow(row);
        
        taskCounter++;
    }
    
    public ArrayList<Task> getTasks() {
        return new ArrayList<>(tasks);
    }
    
    public boolean hasTasks() {
        return !tasks.isEmpty();
    }
}
