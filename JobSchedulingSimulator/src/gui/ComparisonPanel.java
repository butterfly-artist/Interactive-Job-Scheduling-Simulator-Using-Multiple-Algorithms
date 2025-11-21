package gui;

import model.PerformanceMetrics;
import model.SchedulingResult;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel for comparing multiple scheduling algorithms
 */
public class ComparisonPanel extends JPanel {
    private JTable comparisonTable;
    private DefaultTableModel tableModel;
    private ArrayList<SchedulingResult> results;
    
    public ComparisonPanel() {
        results = new ArrayList<>();
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createTitledBorder("Algorithm Comparison"));
        
        // Create comparison table
        String[] columnNames = {
            "Algorithm", 
            "Avg Waiting Time", 
            "Avg Turnaround Time", 
            "Avg Response Time",
            "CPU Utilization (%)",
            "Throughput",
            "Context Switches"
        };
        
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        comparisonTable = new JTable(tableModel);
        comparisonTable.setFont(new Font("Monospaced", Font.PLAIN, 12));
        comparisonTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 11));
        comparisonTable.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(comparisonTable);
        
        // Info label
        JLabel infoLabel = new JLabel("Run multiple algorithms to compare their performance");
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        infoLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        
        add(infoLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    public void addResult(SchedulingResult result) {
        if (result == null || result.getMetrics() == null) {
            return;
        }
        
        // Check if algorithm already exists
        for (int i = 0; i < results.size(); i++) {
            if (results.get(i).getAlgorithmName().equals(result.getAlgorithmName())) {
                results.set(i, result);
                updateTable();
                return;
            }
        }
        
        results.add(result);
        updateTable();
    }
    
    private void updateTable() {
        tableModel.setRowCount(0);
        
        for (SchedulingResult result : results) {
            PerformanceMetrics metrics = result.getMetrics();
            
            Object[] row = {
                result.getAlgorithmName(),
                String.format("%.2f", metrics.getAverageWaitingTime()),
                String.format("%.2f", metrics.getAverageTurnaroundTime()),
                String.format("%.2f", metrics.getAverageResponseTime()),
                String.format("%.2f", metrics.getCpuUtilization()),
                String.format("%.4f", metrics.getThroughput()),
                metrics.getContextSwitches()
            };
            
            tableModel.addRow(row);
        }
        
        // Highlight best values
        highlightBestValues();
    }
    
    private void highlightBestValues() {
        // This could be enhanced with custom cell renderers
        // For now, the table shows all values clearly
    }
    
    public void clearComparison() {
        results.clear();
        tableModel.setRowCount(0);
    }
    
    public ArrayList<SchedulingResult> getResults() {
        return new ArrayList<>(results);
    }
}
