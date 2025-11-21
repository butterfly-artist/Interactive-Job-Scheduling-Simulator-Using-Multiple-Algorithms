package model;

import java.util.ArrayList;

/**
 * Stores the results of a scheduling algorithm execution
 */
public class SchedulingResult {
    private String algorithmName;
    private ArrayList<GanttEntry> ganttChart;
    private ArrayList<Task> completedTasks;
    private PerformanceMetrics metrics;
    private int totalTime;
    
    public SchedulingResult(String algorithmName) {
        this.algorithmName = algorithmName;
        this.ganttChart = new ArrayList<>();
        this.completedTasks = new ArrayList<>();
    }
    
    public void addGanttEntry(String taskId, String taskName, int startTime, int endTime, String color) {
        ganttChart.add(new GanttEntry(taskId, taskName, startTime, endTime, color));
    }
    
    public void addCompletedTask(Task task) {
        completedTasks.add(new Task(task));
    }
    
    public void setMetrics(PerformanceMetrics metrics) {
        this.metrics = metrics;
    }
    
    public void setTotalTime(int totalTime) {
        this.totalTime = totalTime;
    }
    
    // Getters
    public String getAlgorithmName() {
        return algorithmName;
    }
    
    public ArrayList<GanttEntry> getGanttChart() {
        return ganttChart;
    }
    
    public ArrayList<Task> getCompletedTasks() {
        return completedTasks;
    }
    
    public PerformanceMetrics getMetrics() {
        return metrics;
    }
    
    public int getTotalTime() {
        return totalTime;
    }
    
    /**
     * Represents a single entry in the Gantt chart
     */
    public static class GanttEntry {
        private String taskId;
        private String taskName;
        private int startTime;
        private int endTime;
        private String color;
        
        public GanttEntry(String taskId, String taskName, int startTime, int endTime, String color) {
            this.taskId = taskId;
            this.taskName = taskName;
            this.startTime = startTime;
            this.endTime = endTime;
            this.color = color;
        }
        
        public String getTaskId() {
            return taskId;
        }
        
        public String getTaskName() {
            return taskName;
        }
        
        public int getStartTime() {
            return startTime;
        }
        
        public int getEndTime() {
            return endTime;
        }
        
        public int getDuration() {
            return endTime - startTime;
        }
        
        public String getColor() {
            return color;
        }
        
        @Override
        public String toString() {
            return String.format("[%s: %d-%d]", taskName, startTime, endTime);
        }
    }
}
