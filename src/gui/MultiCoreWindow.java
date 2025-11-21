package gui;

import model.SchedulingResult;
import model.Task;
import scheduler.MultiCoreScheduler;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Window for multi-core scheduling simulation
 */
public class MultiCoreWindow extends JFrame {
    private TaskInputPanel taskInputPanel;
    private JSpinner coreCountSpinner;
    private JComboBox<String> algorithmComboBox;
    private JSpinner timeQuantumSpinner;
    private GanttChartPanel ganttChartPanel;
    private MetricsPanel metricsPanel;
    private JButton runButton;
    private JButton closeButton;
    
    private MultiCoreScheduler scheduler;
    
    public MultiCoreWindow() {
        scheduler = new MultiCoreScheduler(2);
        
        setTitle("Multi-Core CPU Scheduling Simulator");
        setSize(1200, 800);
        setLocationRelativeTo(null);
        
        initializeComponents();
        layoutComponents();
    }
    
    private void initializeComponents() {
        taskInputPanel = new TaskInputPanel();
        
        coreCountSpinner = new JSpinner(new SpinnerNumberModel(2, 1, 8, 1));
        coreCountSpinner.addChangeListener(e -> {
            int cores = (Integer) coreCountSpinner.getValue();
            scheduler.setNumberOfCores(cores);
        });
        
        String[] algorithms = {
            "Multi-Core FCFS",
            "Multi-Core SJF",
            "Multi-Core Round Robin"
        };
        algorithmComboBox = new JComboBox<>(algorithms);
        
        timeQuantumSpinner = new JSpinner(new SpinnerNumberModel(2, 1, 10, 1));
        
        ganttChartPanel = new GanttChartPanel();
        metricsPanel = new MetricsPanel();
        
        runButton = new JButton("Run Multi-Core Simulation");
        runButton.setFont(new Font("Arial", Font.BOLD, 14));
        runButton.setBackground(new Color(76, 175, 80));
        runButton.setForeground(Color.WHITE);
        runButton.setFocusPainted(false);
        runButton.addActionListener(e -> runSimulation());
        
        closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Left panel
        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.add(taskInputPanel, BorderLayout.CENTER);
        
        // Control panel
        JPanel controlPanel = new JPanel(new GridBagLayout());
        controlPanel.setBorder(BorderFactory.createTitledBorder("Multi-Core Configuration"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        controlPanel.add(new JLabel("Number of Cores:"), gbc);
        gbc.gridx = 1;
        controlPanel.add(coreCountSpinner, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        controlPanel.add(new JLabel("Algorithm:"), gbc);
        gbc.gridx = 1;
        controlPanel.add(algorithmComboBox, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        controlPanel.add(new JLabel("Time Quantum:"), gbc);
        gbc.gridx = 1;
        controlPanel.add(timeQuantumSpinner, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(runButton);
        buttonPanel.add(closeButton);
        controlPanel.add(buttonPanel, gbc);
        
        leftPanel.add(controlPanel, BorderLayout.SOUTH);
        
        // Right panel
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        
        JScrollPane ganttScroll = new JScrollPane(ganttChartPanel);
        ganttScroll.setBorder(BorderFactory.createTitledBorder("Multi-Core Gantt Chart"));
        ganttScroll.setPreferredSize(new Dimension(0, 200));
        
        rightPanel.add(ganttScroll, BorderLayout.NORTH);
        rightPanel.add(metricsPanel, BorderLayout.CENTER);
        
        // Split pane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setDividerLocation(450);
        splitPane.setResizeWeight(0.35);
        
        add(splitPane, BorderLayout.CENTER);
    }
    
    private void runSimulation() {
        if (!taskInputPanel.hasTasks()) {
            JOptionPane.showMessageDialog(this,
                "Please add at least one task!",
                "No Tasks",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        ArrayList<Task> tasks = taskInputPanel.getTasks();
        String algorithm = (String) algorithmComboBox.getSelectedItem();
        
        try {
            SchedulingResult result = null;
            
            if (algorithm.contains("FCFS")) {
                result = scheduler.scheduleMultiCoreFCFS(tasks);
            } else if (algorithm.contains("SJF")) {
                result = scheduler.scheduleMultiCoreSJF(tasks);
            } else if (algorithm.contains("Round Robin")) {
                int timeQuantum = (Integer) timeQuantumSpinner.getValue();
                result = scheduler.scheduleMultiCoreRoundRobin(tasks, timeQuantum);
            }
            
            if (result != null) {
                ganttChartPanel.setResult(result);
                metricsPanel.displayMetrics(result);
                
                JOptionPane.showMessageDialog(this,
                    "Multi-core simulation completed!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}
