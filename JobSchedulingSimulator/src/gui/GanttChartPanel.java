package gui;

import model.SchedulingResult;
import model.SchedulingResult.GanttEntry;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Custom panel for drawing Gantt charts
 */
public class GanttChartPanel extends JPanel {
    private SchedulingResult result;
    private static final int CHART_HEIGHT = 60;
    private static final int TIME_SCALE = 30; // pixels per time unit
    private static final int MARGIN = 50;
    private static final int TOP_MARGIN = 40;
    
    public GanttChartPanel() {
        setPreferredSize(new Dimension(800, 150));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(Color.GRAY));
    }
    
    public void setResult(SchedulingResult result) {
        this.result = result;
        
        // Adjust preferred size based on total time
        if (result != null && result.getTotalTime() > 0) {
            int width = Math.max(800, result.getTotalTime() * TIME_SCALE + 2 * MARGIN);
            setPreferredSize(new Dimension(width, 150));
        }
        
        revalidate();
        repaint();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (result == null || result.getGanttChart().isEmpty()) {
            g.setColor(Color.GRAY);
            g.setFont(new Font("Arial", Font.PLAIN, 14));
            g.drawString("No scheduling result to display", 20, 70);
            return;
        }
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw title
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString(result.getAlgorithmName(), MARGIN, 20);
        
        ArrayList<GanttEntry> ganttChart = result.getGanttChart();
        
        // Draw Gantt chart blocks
        for (GanttEntry entry : ganttChart) {
            int x = MARGIN + entry.getStartTime() * TIME_SCALE;
            int width = entry.getDuration() * TIME_SCALE;
            
            // Draw task block
            g2d.setColor(parseColor(entry.getColor()));
            g2d.fillRect(x, TOP_MARGIN, width, CHART_HEIGHT);
            
            // Draw border
            g2d.setColor(Color.BLACK);
            g2d.drawRect(x, TOP_MARGIN, width, CHART_HEIGHT);
            
            // Draw task name
            g2d.setFont(new Font("Arial", Font.BOLD, 12));
            FontMetrics fm = g2d.getFontMetrics();
            String label = entry.getTaskName();
            int labelWidth = fm.stringWidth(label);
            
            if (labelWidth < width - 4) {
                int labelX = x + (width - labelWidth) / 2;
                int labelY = TOP_MARGIN + (CHART_HEIGHT + fm.getAscent()) / 2 - 2;
                g2d.setColor(Color.BLACK);
                g2d.drawString(label, labelX, labelY);
            }
        }
        
        // Draw time axis
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.PLAIN, 10));
        
        int timelineY = TOP_MARGIN + CHART_HEIGHT + 5;
        g2d.drawLine(MARGIN, timelineY, MARGIN + result.getTotalTime() * TIME_SCALE, timelineY);
        
        // Draw time markers
        for (GanttEntry entry : ganttChart) {
            int x = MARGIN + entry.getStartTime() * TIME_SCALE;
            g2d.drawLine(x, timelineY, x, timelineY + 5);
            g2d.drawString(String.valueOf(entry.getStartTime()), x - 5, timelineY + 18);
        }
        
        // Draw final time marker
        int finalX = MARGIN + result.getTotalTime() * TIME_SCALE;
        g2d.drawLine(finalX, timelineY, finalX, timelineY + 5);
        g2d.drawString(String.valueOf(result.getTotalTime()), finalX - 5, timelineY + 18);
    }
    
    /**
     * Parse color string to Color object
     */
    private Color parseColor(String colorStr) {
        try {
            if (colorStr.startsWith("#")) {
                return Color.decode(colorStr);
            }
        } catch (Exception e) {
            // Return default color if parsing fails
        }
        return new Color(100, 150, 200);
    }
}
