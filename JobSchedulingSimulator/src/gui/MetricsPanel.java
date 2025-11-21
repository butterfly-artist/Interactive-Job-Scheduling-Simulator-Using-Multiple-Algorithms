package gui;

import model.PerformanceMetrics;
import model.SchedulingResult;
import model.Task;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel for displaying performance metrics
 */
public class MetricsPanel extends JPanel {
    private JTable taskTable;
    private DefaultTableModel tableModel;
    private JTextArea summaryArea;
    
    public MetricsPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createTitledBorder("Performance Metrics"));
        
        // Create task details table
        String[] columnNames = {"Task", "Arrival", "Burst", "Priority", "Start", "Completion", "Waiting", "Turnaround", "Response"};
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
        
        JScrollPane tableScroll = new JScrollPane(taskTable);
        tableScroll.setPreferredSize(new Dimension(0, 200));
        
        // Create summary area
        summaryArea = new JTextArea(6, 40);
        summaryArea.setEditable(false);
        summaryArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        summaryArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JScrollPane summaryScroll = new JScrollPane(summaryArea);
        
        // Layout
        add(tableScroll, BorderLayout.CENTER);
        add(summaryScroll, BorderLayout.SOUTH);
    }
    
    public void displayMetrics(SchedulingResult result) {
        if (result == null) {
            clearMetrics();
            return;
        }
        
        // Clear existing data
        tableModel.setRowCount(0);
        
        // Populate task table
        ArrayList<Task> tasks = result.getCompletedTasks();
        for (Task task : tasks) {
            Object[] row = {
                task.getTaskName(),
                task.getArrivalTime(),
                task.getBurstTime(),
                task.getPriority(),
                task.getStartTime(),
                task.getCompletionTime(),
                task.getWaitingTime(),
                task.getTurnaroundTime(),
                task.getResponseTime()
            };
            tableModel.addRow(row);
        }
        
        // Display summary metrics
        PerformanceMetrics metrics = result.getMetrics();
        if (metrics != null) {
            StringBuilder summary = new StringBuilder();
            summary.append("═══════════════════════════════════════════════════════════\n");
            summary.append(String.format("  Algorithm: %s\n", result.getAlgorithmName()));
            summary.append("═══════════════════════════════════════════════════════════\n");
            summary.append(String.format("  Average Waiting Time:      %.2f time units\n", metrics.getAverageWaitingTime()));
            summary.append(String.format("  Average Turnaround Time:   %.2f time units\n", metrics.getAverageTurnaroundTime()));
            summary.append(String.format("  Average Response Time:     %.2f time units\n", metrics.getAverageResponseTime()));
            summary.append(String.format("  CPU Utilization:           %.2f%%\n", metrics.getCpuUtilization()));
            summary.append(String.format("  Throughput:                %.4f tasks/unit\n", metrics.getThroughput()));
            summary.append(String.format("  Context Switches:          %d\n", metrics.getContextSwitches()));
            summary.append(String.format("  Total Time:                %d time units\n", metrics.getTotalTime()));
            summary.append("═══════════════════════════════════════════════════════════\n");
            
            summaryArea.setText(summary.toString());
        }
    }
    
    public void clearMetrics() {
        tableModel.setRowCount(0);
        summaryArea.setText("");
    }
}
