package model;

/**
 * Represents a process/task in the CPU scheduling simulation.
 * Tracks all state information and timing metrics.
 */
public class Task {
    // Task identification
    private String taskId;
    private String taskName;
    
    // Timing attributes
    private int arrivalTime;
    private int burstTime;
    private int remainingTime;
    private int priority;
    
    // State tracking
    private TaskState state;
    private int startTime;
    private int completionTime;
    private int waitingTime;
    private int turnaroundTime;
    private int responseTime;
    private boolean hasStarted;
    
    // For aging mechanism
    private int originalPriority;
    private int waitingPeriod;
    
    // Visual representation
    private String color;
    
    public enum TaskState {
        NEW, READY, RUNNING, WAITING, COMPLETED
    }
    
    /**
     * Constructor for creating a new task
     */
    public Task(String taskId, String taskName, int arrivalTime, int burstTime, int priority) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.remainingTime = burstTime;
        this.priority = priority;
        this.originalPriority = priority;
        this.state = TaskState.NEW;
        this.startTime = -1;
        this.completionTime = -1;
        this.waitingTime = 0;
        this.turnaroundTime = 0;
        this.responseTime = -1;
        this.hasStarted = false;
        this.waitingPeriod = 0;
        this.color = generateColor();
    }
    
    /**
     * Copy constructor for simulation purposes
     */
    public Task(Task other) {
        this.taskId = other.taskId;
        this.taskName = other.taskName;
        this.arrivalTime = other.arrivalTime;
        this.burstTime = other.burstTime;
        this.remainingTime = other.remainingTime;
        this.priority = other.priority;
        this.originalPriority = other.originalPriority;
        this.state = other.state;
        this.startTime = other.startTime;
        this.completionTime = other.completionTime;
        this.waitingTime = other.waitingTime;
        this.turnaroundTime = other.turnaroundTime;
        this.responseTime = other.responseTime;
        this.hasStarted = other.hasStarted;
        this.waitingPeriod = other.waitingPeriod;
        this.color = other.color;
    }
    
    /**
     * Generate a unique color for this task
     */
    private String generateColor() {
        int hash = taskId.hashCode();
        int r = (hash & 0xFF0000) >> 16;
        int g = (hash & 0x00FF00) >> 8;
        int b = hash & 0x0000FF;
        
        // Ensure colors are not too dark
        r = Math.max(100, r);
        g = Math.max(100, g);
        b = Math.max(100, b);
        
        return String.format("#%02X%02X%02X", r, g, b);
    }
    
    /**
     * Execute the task for one time unit
     */
    public void execute() {
        if (!hasStarted) {
            hasStarted = true;
        }
        if (remainingTime > 0) {
            remainingTime--;
        }
    }
    
    /**
     * Apply aging to increase priority
     */
    public void applyAging(int increment) {
        this.priority = Math.max(1, this.priority - increment); // Lower number = higher priority
        this.waitingPeriod = 0;
    }
    
    /**
     * Increment waiting period
     */
    public void incrementWaitingPeriod() {
        this.waitingPeriod++;
    }
    
    /**
     * Reset task to initial state
     */
    public void reset() {
        this.remainingTime = this.burstTime;
        this.state = TaskState.NEW;
        this.startTime = -1;
        this.completionTime = -1;
        this.waitingTime = 0;
        this.turnaroundTime = 0;
        this.responseTime = -1;
        this.hasStarted = false;
        this.priority = this.originalPriority;
        this.waitingPeriod = 0;
    }
    
    /**
     * Check if task is completed
     */
    public boolean isCompleted() {
        return remainingTime == 0;
    }
    
    // Getters and Setters
    public String getTaskId() {
        return taskId;
    }
    
    public String getTaskName() {
        return taskName;
    }
    
    public int getArrivalTime() {
        return arrivalTime;
    }
    
    public int getBurstTime() {
        return burstTime;
    }
    
    public int getRemainingTime() {
        return remainingTime;
    }
    
    public void setRemainingTime(int remainingTime) {
        this.remainingTime = remainingTime;
    }
    
    public int getPriority() {
        return priority;
    }
    
    public void setPriority(int priority) {
        this.priority = priority;
    }
    
    public int getOriginalPriority() {
        return originalPriority;
    }
    
    public TaskState getState() {
        return state;
    }
    
    public void setState(TaskState state) {
        this.state = state;
    }
    
    public int getStartTime() {
        return startTime;
    }
    
    public void setStartTime(int startTime) {
        if (this.startTime == -1) {
            this.startTime = startTime;
            this.responseTime = startTime - arrivalTime;
        }
    }
    
    public int getCompletionTime() {
        return completionTime;
    }
    
    public void setCompletionTime(int completionTime) {
        this.completionTime = completionTime;
        this.turnaroundTime = completionTime - arrivalTime;
        this.waitingTime = turnaroundTime - burstTime;
    }
    
    public int getWaitingTime() {
        return waitingTime;
    }
    
    public void setWaitingTime(int waitingTime) {
        this.waitingTime = waitingTime;
    }
    
    public int getTurnaroundTime() {
        return turnaroundTime;
    }
    
    public void setTurnaroundTime(int turnaroundTime) {
        this.turnaroundTime = turnaroundTime;
    }
    
    public int getResponseTime() {
        return responseTime;
    }
    
    public void setResponseTime(int responseTime) {
        this.responseTime = responseTime;
    }
    
    public boolean hasStarted() {
        return hasStarted;
    }
    
    public void setHasStarted(boolean hasStarted) {
        this.hasStarted = hasStarted;
    }
    
    public int getWaitingPeriod() {
        return waitingPeriod;
    }
    
    public String getColor() {
        return color;
    }
    
    @Override
    public String toString() {
        return String.format("Task[%s: AT=%d, BT=%d, P=%d, RT=%d]", 
            taskName, arrivalTime, burstTime, priority, remainingTime);
    }
}
