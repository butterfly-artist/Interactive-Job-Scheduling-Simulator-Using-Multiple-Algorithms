package model;

/**
 * Stores performance metrics for scheduling algorithms
 */
public class PerformanceMetrics {
    private double averageWaitingTime;
    private double averageTurnaroundTime;
    private double averageResponseTime;
    private double cpuUtilization;
    private double throughput;
    private int totalTasks;
    private int totalTime;
    private int contextSwitches;
    
    public PerformanceMetrics() {
        this.averageWaitingTime = 0.0;
        this.averageTurnaroundTime = 0.0;
        this.averageResponseTime = 0.0;
        this.cpuUtilization = 0.0;
        this.throughput = 0.0;
        this.totalTasks = 0;
        this.totalTime = 0;
        this.contextSwitches = 0;
    }
    
    // Getters and Setters
    public double getAverageWaitingTime() {
        return averageWaitingTime;
    }
    
    public void setAverageWaitingTime(double averageWaitingTime) {
        this.averageWaitingTime = averageWaitingTime;
    }
    
    public double getAverageTurnaroundTime() {
        return averageTurnaroundTime;
    }
    
    public void setAverageTurnaroundTime(double averageTurnaroundTime) {
        this.averageTurnaroundTime = averageTurnaroundTime;
    }
    
    public double getAverageResponseTime() {
        return averageResponseTime;
    }
    
    public void setAverageResponseTime(double averageResponseTime) {
        this.averageResponseTime = averageResponseTime;
    }
    
    public double getCpuUtilization() {
        return cpuUtilization;
    }
    
    public void setCpuUtilization(double cpuUtilization) {
        this.cpuUtilization = cpuUtilization;
    }
    
    public double getThroughput() {
        return throughput;
    }
    
    public void setThroughput(double throughput) {
        this.throughput = throughput;
    }
    
    public int getTotalTasks() {
        return totalTasks;
    }
    
    public void setTotalTasks(int totalTasks) {
        this.totalTasks = totalTasks;
    }
    
    public int getTotalTime() {
        return totalTime;
    }
    
    public void setTotalTime(int totalTime) {
        this.totalTime = totalTime;
    }
    
    public int getContextSwitches() {
        return contextSwitches;
    }
    
    public void setContextSwitches(int contextSwitches) {
        this.contextSwitches = contextSwitches;
    }
    
    @Override
    public String toString() {
        return String.format(
            "Metrics[AvgWT=%.2f, AvgTAT=%.2f, AvgRT=%.2f, CPU=%.2f%%, Throughput=%.2f, CS=%d]",
            averageWaitingTime, averageTurnaroundTime, averageResponseTime,
            cpuUtilization, throughput, contextSwitches
        );
    }
}
