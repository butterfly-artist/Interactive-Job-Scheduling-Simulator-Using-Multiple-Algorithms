package gui;

import model.SchedulingResult;
import model.Task;
import scheduler.Scheduler;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Main application window
 */
public class MainWindow extends JFrame {
    private TaskInputPanel taskInputPanel;
    private JPanel algorithmPanel;
    private JPanel controlPanel;
    private GanttChartPanel ganttChartPanel;
    private MetricsPanel metricsPanel;
    private ComparisonPanel comparisonPanel;
    
    private JComboBox<String> algorithmComboBox;
    private JSpinner timeQuantumSpinner;
    private JSpinner agingThresholdSpinner;
    private JButton runButton;
    private JButton compareAllButton;
    private JButton resetButton;
    private JButton exportButton;
    
    private Scheduler scheduler;
    private SchedulingResult currentResult;
    
    public MainWindow() {
        scheduler = new Scheduler();
        
        setTitle("Interactive Job Scheduling Simulator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1400, 900);
        setLocationRelativeTo(null);
        
        createMenuBar();
        initializeComponents();
        layoutComponents();
        
        setVisible(true);
    }
    
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // File menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem exportItem = new JMenuItem("Export Results");
        exportItem.addActionListener(e -> exportResults());
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exportItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        
        // Simulation menu
        JMenu simulationMenu = new JMenu("Simulation");
        JMenuItem runItem = new JMenuItem("Run Simulation");
        runItem.addActionListener(e -> runSimulation());
        JMenuItem compareItem = new JMenuItem("Compare All Algorithms");
        compareItem.addActionListener(e -> compareAllAlgorithms());
        JMenuItem resetItem = new JMenuItem("Reset");
        resetItem.addActionListener(e -> resetSimulation());
        simulationMenu.add(runItem);
        simulationMenu.add(compareItem);
        simulationMenu.addSeparator();
        simulationMenu.add(resetItem);
        
        // Advanced menu
        JMenu advancedMenu = new JMenu("Advanced");
        JMenuItem multiCoreItem = new JMenuItem("Multi-Core Simulator");
        multiCoreItem.addActionListener(e -> openMultiCoreSimulator());
        advancedMenu.add(multiCoreItem);
        
        // Help menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAboutDialog());
        JMenuItem guideItem = new JMenuItem("User Guide");
        guideItem.addActionListener(e -> showUserGuide());
        helpMenu.add(guideItem);
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(simulationMenu);
        menuBar.add(advancedMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private void openMultiCoreSimulator() {
        MultiCoreWindow multiCoreWindow = new MultiCoreWindow();
        multiCoreWindow.setVisible(true);
    }
    
    private void showAboutDialog() {
        String message = "Interactive Job Scheduling Simulator\n\n" +
                        "Version 1.0\n\n" +
                        "A comprehensive educational tool for understanding\n" +
                        "CPU scheduling algorithms in Operating Systems.\n\n" +
                        "Features:\n" +
                        "• 6 Scheduling Algorithms\n" +
                        "• Multi-Core Simulation\n" +
                        "• Real-Time Visualization\n" +
                        "• Performance Metrics\n" +
                        "• Algorithm Comparison\n\n" +
                        "Built with Java Swing";
        
        JOptionPane.showMessageDialog(this, message, "About", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showUserGuide() {
        String guide = "QUICK START GUIDE\n\n" +
                      "1. ADD TASKS\n" +
                      "   • Enter task details (name, arrival, burst, priority)\n" +
                      "   • Click 'Add Task' or use 'Load Sample'\n\n" +
                      "2. SELECT ALGORITHM\n" +
                      "   • Choose from dropdown menu\n" +
                      "   • Configure parameters if needed\n\n" +
                      "3. RUN SIMULATION\n" +
                      "   • Click 'Run Simulation'\n" +
                      "   • View Gantt chart and metrics\n\n" +
                      "4. COMPARE ALGORITHMS\n" +
                      "   • Click 'Compare All Algorithms'\n" +
                      "   • Check Comparison tab\n\n" +
                      "5. ADVANCED FEATURES\n" +
                      "   • Multi-Core: Advanced > Multi-Core Simulator\n" +
                      "   • Export: File > Export Results\n\n" +
                      "For detailed documentation, see README.md";
        
        JTextArea textArea = new JTextArea(guide);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 400));
        
        JOptionPane.showMessageDialog(this, scrollPane, "User Guide", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void initializeComponents() {
        // Task input panel
        taskInputPanel = new TaskInputPanel();
        
        // Algorithm selection panel
        algorithmPanel = createAlgorithmPanel();
        
        // Control panel
        controlPanel = createControlPanel();
        
        // Gantt chart panel
        ganttChartPanel = new GanttChartPanel();
        
        // Metrics panel
        metricsPanel = new MetricsPanel();
        
        // Comparison panel
        comparisonPanel = new ComparisonPanel();
    }
    
    private JPanel createAlgorithmPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Algorithm Selection"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Algorithm dropdown
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Algorithm:"), gbc);
        
        gbc.gridx = 1; gbc.gridwidth = 2;
        String[] algorithms = {
            "FCFS (First-Come, First-Served)",
            "SJF (Shortest Job First)",
            "Priority Scheduling",
            "Round Robin",
            "SRTF (Shortest Remaining Time First)",
            "Priority with Aging"
        };
        algorithmComboBox = new JComboBox<>(algorithms);
        algorithmComboBox.addActionListener(e -> updateParameterVisibility());
        panel.add(algorithmComboBox, gbc);
        
        // Time Quantum (for Round Robin)
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        JLabel tqLabel = new JLabel("Time Quantum:");
        tqLabel.setName("tqLabel");
        panel.add(tqLabel, gbc);
        
        gbc.gridx = 1;
        timeQuantumSpinner = new JSpinner(new SpinnerNumberModel(2, 1, 10, 1));
        timeQuantumSpinner.setName("tqSpinner");
        panel.add(timeQuantumSpinner, gbc);
        
        // Aging Threshold (for Priority with Aging)
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel agingLabel = new JLabel("Aging Threshold:");
        agingLabel.setName("agingLabel");
        panel.add(agingLabel, gbc);
        
        gbc.gridx = 1;
        agingThresholdSpinner = new JSpinner(new SpinnerNumberModel(3, 1, 10, 1));
        agingThresholdSpinner.setName("agingSpinner");
        panel.add(agingThresholdSpinner, gbc);
        
        // Initial visibility setup - hide parameters by default
        timeQuantumSpinner.setVisible(false);
        agingThresholdSpinner.setVisible(false);
        for (Component comp : panel.getComponents()) {
            if (comp.getName() != null) {
                if (comp.getName().equals("tqLabel")) {
                    comp.setVisible(false);
                } else if (comp.getName().equals("agingLabel")) {
                    comp.setVisible(false);
                }
            }
        }
        
        return panel;
    }
    
    private void updateParameterVisibility() {
        if (algorithmPanel == null) return;
        
        String selected = (String) algorithmComboBox.getSelectedItem();
        
        // Find components by name
        Component[] components = algorithmPanel.getComponents();
        for (Component comp : components) {
            if (comp.getName() != null) {
                if (comp.getName().equals("tqLabel") || comp.getName().equals("tqSpinner")) {
                    comp.setVisible(selected.contains("Round Robin"));
                } else if (comp.getName().equals("agingLabel") || comp.getName().equals("agingSpinner")) {
                    comp.setVisible(selected.contains("Aging"));
                }
            }
        }
        
        algorithmPanel.revalidate();
        algorithmPanel.repaint();
    }
    
    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Control Panel"));
        
        runButton = new JButton("Run Simulation");
        runButton.setFont(new Font("Arial", Font.BOLD, 14));
        runButton.setBackground(new Color(76, 175, 80));
        runButton.setForeground(Color.WHITE);
        runButton.setFocusPainted(false);
        runButton.addActionListener(e -> runSimulation());
        
        compareAllButton = new JButton("Compare All Algorithms");
        compareAllButton.setFont(new Font("Arial", Font.BOLD, 14));
        compareAllButton.setBackground(new Color(33, 150, 243));
        compareAllButton.setForeground(Color.WHITE);
        compareAllButton.setFocusPainted(false);
        compareAllButton.addActionListener(e -> compareAllAlgorithms());
        
        resetButton = new JButton("Reset");
        resetButton.setFont(new Font("Arial", Font.BOLD, 14));
        resetButton.addActionListener(e -> resetSimulation());
        
        exportButton = new JButton("Export Results");
        exportButton.setFont(new Font("Arial", Font.BOLD, 14));
        exportButton.addActionListener(e -> exportResults());
        
        panel.add(runButton);
        panel.add(compareAllButton);
        panel.add(resetButton);
        panel.add(exportButton);
        
        return panel;
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Left panel (input and controls)
        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.add(taskInputPanel, BorderLayout.CENTER);
        
        JPanel bottomLeftPanel = new JPanel(new BorderLayout(5, 5));
        bottomLeftPanel.add(algorithmPanel, BorderLayout.NORTH);
        bottomLeftPanel.add(controlPanel, BorderLayout.CENTER);
        leftPanel.add(bottomLeftPanel, BorderLayout.SOUTH);
        
        // Right panel (visualization and metrics)
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        
        // Gantt chart with scroll
        JScrollPane ganttScroll = new JScrollPane(ganttChartPanel);
        ganttScroll.setBorder(BorderFactory.createTitledBorder("Gantt Chart Visualization"));
        ganttScroll.setPreferredSize(new Dimension(0, 200));
        
        // Tabbed pane for metrics and comparison
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Metrics", metricsPanel);
        tabbedPane.addTab("Comparison", comparisonPanel);
        
        rightPanel.add(ganttScroll, BorderLayout.NORTH);
        rightPanel.add(tabbedPane, BorderLayout.CENTER);
        
        // Split pane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setDividerLocation(500);
        splitPane.setResizeWeight(0.35);
        
        add(splitPane, BorderLayout.CENTER);
        
        // Status bar
        JLabel statusBar = new JLabel("Ready to simulate CPU scheduling algorithms");
        statusBar.setBorder(BorderFactory.createEtchedBorder());
        add(statusBar, BorderLayout.SOUTH);
    }
    
    private void runSimulation() {
        if (!taskInputPanel.hasTasks()) {
            JOptionPane.showMessageDialog(this, 
                "Please add at least one task before running simulation!", 
                "No Tasks", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        ArrayList<Task> tasks = taskInputPanel.getTasks();
        String algorithm = (String) algorithmComboBox.getSelectedItem();
        
        try {
            SchedulingResult result = null;
            
            if (algorithm.contains("FCFS")) {
                result = scheduler.scheduleFCFS(tasks);
            } else if (algorithm.contains("SJF")) {
                result = scheduler.scheduleSJF(tasks);
            } else if (algorithm.contains("Priority") && !algorithm.contains("Aging")) {
                result = scheduler.schedulePriority(tasks);
            } else if (algorithm.contains("Round Robin")) {
                int timeQuantum = (Integer) timeQuantumSpinner.getValue();
                result = scheduler.scheduleRoundRobin(tasks, timeQuantum);
            } else if (algorithm.contains("SRTF")) {
                result = scheduler.scheduleSRTF(tasks);
            } else if (algorithm.contains("Aging")) {
                int agingThreshold = (Integer) agingThresholdSpinner.getValue();
                result = scheduler.schedulePriorityWithAging(tasks, agingThreshold);
            }
            
            if (result != null) {
                currentResult = result;
                ganttChartPanel.setResult(result);
                metricsPanel.displayMetrics(result);
                comparisonPanel.addResult(result);
                
                JOptionPane.showMessageDialog(this, 
                    "Simulation completed successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Error during simulation: " + ex.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    
    private void compareAllAlgorithms() {
        if (!taskInputPanel.hasTasks()) {
            JOptionPane.showMessageDialog(this, 
                "Please add at least one task before comparison!", 
                "No Tasks", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        ArrayList<Task> tasks = taskInputPanel.getTasks();
        comparisonPanel.clearComparison();
        
        try {
            // Run all algorithms
            SchedulingResult fcfs = scheduler.scheduleFCFS(tasks);
            comparisonPanel.addResult(fcfs);
            
            SchedulingResult sjf = scheduler.scheduleSJF(tasks);
            comparisonPanel.addResult(sjf);
            
            SchedulingResult priority = scheduler.schedulePriority(tasks);
            comparisonPanel.addResult(priority);
            
            int timeQuantum = (Integer) timeQuantumSpinner.getValue();
            SchedulingResult rr = scheduler.scheduleRoundRobin(tasks, timeQuantum);
            comparisonPanel.addResult(rr);
            
            SchedulingResult srtf = scheduler.scheduleSRTF(tasks);
            comparisonPanel.addResult(srtf);
            
            int agingThreshold = (Integer) agingThresholdSpinner.getValue();
            SchedulingResult aging = scheduler.schedulePriorityWithAging(tasks, agingThreshold);
            comparisonPanel.addResult(aging);
            
            // Display the last result
            currentResult = aging;
            ganttChartPanel.setResult(aging);
            metricsPanel.displayMetrics(aging);
            
            JOptionPane.showMessageDialog(this, 
                "All algorithms compared successfully!\nCheck the Comparison tab.", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Error during comparison: " + ex.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    
    private void resetSimulation() {
        ganttChartPanel.setResult(null);
        metricsPanel.clearMetrics();
        currentResult = null;
    }
    
    private void exportResults() {
        if (currentResult == null) {
            JOptionPane.showMessageDialog(this, 
                "No results to export! Run a simulation first.", 
                "No Results", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Export Results");
        fileChooser.setSelectedFile(new java.io.File("scheduling_results.txt"));
        
        int userSelection = fileChooser.showSaveDialog(this);
        
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            java.io.File fileToSave = fileChooser.getSelectedFile();
            
            try (java.io.PrintWriter writer = new java.io.PrintWriter(fileToSave)) {
                writer.println("CPU SCHEDULING SIMULATION RESULTS");
                writer.println("==================================");
                writer.println();
                writer.println("Algorithm: " + currentResult.getAlgorithmName());
                writer.println();
                writer.println("Gantt Chart:");
                for (var entry : currentResult.getGanttChart()) {
                    writer.println(entry.toString());
                }
                writer.println();
                writer.println("Performance Metrics:");
                writer.println(currentResult.getMetrics().toString());
                writer.println();
                writer.println("Task Details:");
                for (Task task : currentResult.getCompletedTasks()) {
                    writer.println(task.toString());
                }
                
                JOptionPane.showMessageDialog(this, 
                    "Results exported successfully to:\n" + fileToSave.getAbsolutePath(), 
                    "Export Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, 
                    "Error exporting results: " + ex.getMessage(), 
                    "Export Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create and show GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new MainWindow());
    }
}
