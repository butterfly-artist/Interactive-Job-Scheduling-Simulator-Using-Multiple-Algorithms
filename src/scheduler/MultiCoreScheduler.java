package scheduler;

import model.*;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * Multi-core CPU scheduling simulator
 * Simulates parallel task execution on multiple CPU cores
 */
public class MultiCoreScheduler {
    private int numberOfCores;
    
    public MultiCoreScheduler(int numberOfCores) {
        this.numberOfCores = Math.max(1, Math.min(numberOfCores, 8)); // 1-8 cores
    }
    
    /**
     * Multi-core FCFS scheduling
     */
    public SchedulingResult scheduleMultiCoreFCFS(ArrayList<Task> tasks) {
        SchedulingResult result = new SchedulingResult("Multi-Core FCFS (" + numberOfCores + " cores)");
        ArrayList<Task> tasksCopy = copyTasks(tasks);
        
        // Sort by arrival time
        tasksCopy.sort(Comparator.comparingInt(Task::getArrivalTime));
        
        // Core availability tracker (stores when each core becomes free)
        int[] coreAvailability = new int[numberOfCores];
        ArrayList<Task> completed = new ArrayList<>();
        
        for (Task task : tasksCopy) {
            // Find the earliest available core
            int earliestCore = 0;
            int earliestTime = coreAvailability[0];
            
            for (int i = 1; i < numberOfCores; i++) {
                if (coreAvailability[i] < earliestTime) {
                    earliestTime = coreAvailability[i];
                    earliestCore = i;
                }
            }
            
            // Schedule task on the earliest available core
            int startTime = Math.max(task.getArrivalTime(), coreAvailability[earliestCore]);
            int endTime = startTime + task.getBurstTime();
            
            task.setStartTime(startTime);
            task.setCompletionTime(endTime);
            task.setState(Task.TaskState.COMPLETED);
            
            result.addGanttEntry(task.getTaskId(), 
                               task.getTaskName() + " [Core " + earliestCore + "]", 
                               startTime, endTime, task.getColor());
            
            completed.add(task);
            coreAvailability[earliestCore] = endTime;
        }
        
        // Find total time (when last core finishes)
        int totalTime = 0;
        for (int time : coreAvailability) {
            totalTime = Math.max(totalTime, time);
        }
        
        result.setTotalTime(totalTime);
        result.setMetrics(calculateMetrics(completed, totalTime, completed.size() - 1));
        
        for (Task task : completed) {
            result.addCompletedTask(task);
        }
        
        return result;
    }
    
    /**
     * Multi-core SJF scheduling
     */
    public SchedulingResult scheduleMultiCoreSJF(ArrayList<Task> tasks) {
        SchedulingResult result = new SchedulingResult("Multi-Core SJF (" + numberOfCores + " cores)");
        ArrayList<Task> tasksCopy = copyTasks(tasks);
        ArrayList<Task> readyQueue = new ArrayList<>();
        ArrayList<Task> completed = new ArrayList<>();
        
        int[] coreAvailability = new int[numberOfCores];
        int currentTime = 0;
        
        while (completed.size() < tasksCopy.size()) {
            // Add arrived tasks to ready queue
            for (Task task : tasksCopy) {
                if (task.getArrivalTime() <= currentTime && 
                    task.getState() == Task.TaskState.NEW) {
                    task.setState(Task.TaskState.READY);
                    readyQueue.add(task);
                }
            }
            
            // Sort ready queue by burst time
            readyQueue.sort(Comparator.comparingInt(Task::getBurstTime));
            
            // Find available cores
            ArrayList<Integer> availableCores = new ArrayList<>();
            for (int i = 0; i < numberOfCores; i++) {
                if (coreAvailability[i] <= currentTime) {
                    availableCores.add(i);
                }
            }
            
            // Assign tasks to available cores
            while (!availableCores.isEmpty() && !readyQueue.isEmpty()) {
                int core = availableCores.remove(0);
                Task task = readyQueue.remove(0);
                
                int startTime = Math.max(currentTime, coreAvailability[core]);
                int endTime = startTime + task.getBurstTime();
                
                task.setStartTime(startTime);
                task.setCompletionTime(endTime);
                task.setState(Task.TaskState.COMPLETED);
                
                result.addGanttEntry(task.getTaskId(), 
                                   task.getTaskName() + " [Core " + core + "]", 
                                   startTime, endTime, task.getColor());
                
                completed.add(task);
                coreAvailability[core] = endTime;
            }
            
            if (readyQueue.isEmpty() && completed.size() < tasksCopy.size()) {
                // Jump to next event
                int nextEvent = Integer.MAX_VALUE;
                
                // Check next arrival
                for (Task task : tasksCopy) {
                    if (task.getState() == Task.TaskState.NEW) {
                        nextEvent = Math.min(nextEvent, task.getArrivalTime());
                    }
                }
                
                // Check next core availability
                for (int time : coreAvailability) {
                    if (time > currentTime) {
                        nextEvent = Math.min(nextEvent, time);
                    }
                }
                
                currentTime = nextEvent;
            } else {
                currentTime++;
            }
        }
        
        int totalTime = 0;
        for (int time : coreAvailability) {
            totalTime = Math.max(totalTime, time);
        }
        
        result.setTotalTime(totalTime);
        result.setMetrics(calculateMetrics(completed, totalTime, completed.size() - 1));
        
        for (Task task : completed) {
            result.addCompletedTask(task);
        }
        
        return result;
    }
    
    /**
     * Multi-core Round Robin scheduling
     */
    public SchedulingResult scheduleMultiCoreRoundRobin(ArrayList<Task> tasks, int timeQuantum) {
        SchedulingResult result = new SchedulingResult("Multi-Core Round Robin (" + numberOfCores + " cores, TQ=" + timeQuantum + ")");
        ArrayList<Task> tasksCopy = copyTasks(tasks);
        ArrayList<Task> readyQueue = new ArrayList<>();
        ArrayList<Task> completed = new ArrayList<>();
        
        tasksCopy.sort(Comparator.comparingInt(Task::getArrivalTime));
        
        int currentTime = 0;
        int taskIndex = 0;
        int[] coreAvailability = new int[numberOfCores];
        Task[] coreCurrentTask = new Task[numberOfCores];
        
        while (completed.size() < tasksCopy.size()) {
            // Add newly arrived tasks
            while (taskIndex < tasksCopy.size() && 
                   tasksCopy.get(taskIndex).getArrivalTime() <= currentTime) {
                Task task = tasksCopy.get(taskIndex);
                task.setState(Task.TaskState.READY);
                readyQueue.add(task);
                taskIndex++;
            }
            
            // Process each core
            for (int core = 0; core < numberOfCores; core++) {
                if (coreAvailability[core] <= currentTime) {
                    // Core is available
                    if (coreCurrentTask[core] != null) {
                        // Previous task finished or quantum expired
                        Task prevTask = coreCurrentTask[core];
                        
                        if (prevTask.isCompleted()) {
                            prevTask.setCompletionTime(currentTime);
                            prevTask.setState(Task.TaskState.COMPLETED);
                            completed.add(prevTask);
                        } else {
                            // Put back in ready queue
                            prevTask.setState(Task.TaskState.READY);
                            readyQueue.add(prevTask);
                        }
                        
                        coreCurrentTask[core] = null;
                    }
                    
                    // Assign new task to core
                    if (!readyQueue.isEmpty()) {
                        Task task = readyQueue.remove(0);
                        
                        if (!task.hasStarted()) {
                            task.setStartTime(currentTime);
                            task.setHasStarted(true);
                        }
                        
                        task.setState(Task.TaskState.RUNNING);
                        
                        int executeTime = Math.min(timeQuantum, task.getRemainingTime());
                        int startTime = currentTime;
                        int endTime = currentTime + executeTime;
                        
                        // Execute task
                        for (int i = 0; i < executeTime; i++) {
                            task.execute();
                        }
                        
                        result.addGanttEntry(task.getTaskId(), 
                                           task.getTaskName() + " [Core " + core + "]", 
                                           startTime, endTime, task.getColor());
                        
                        coreAvailability[core] = endTime;
                        coreCurrentTask[core] = task;
                    }
                }
            }
            
            currentTime++;
        }
        
        int totalTime = 0;
        for (int time : coreAvailability) {
            totalTime = Math.max(totalTime, time);
        }
        
        result.setTotalTime(totalTime);
        result.setMetrics(calculateMetrics(completed, totalTime, completed.size() - 1));
        
        for (Task task : completed) {
            result.addCompletedTask(task);
        }
        
        return result;
    }
    
    /**
     * Calculate performance metrics
     */
    private PerformanceMetrics calculateMetrics(ArrayList<Task> completedTasks, int totalTime, int contextSwitches) {
        PerformanceMetrics metrics = new PerformanceMetrics();
        
        if (completedTasks.isEmpty()) {
            return metrics;
        }
        
        double totalWaitingTime = 0;
        double totalTurnaroundTime = 0;
        double totalResponseTime = 0;
        double totalBurstTime = 0;
        
        for (Task task : completedTasks) {
            totalWaitingTime += task.getWaitingTime();
            totalTurnaroundTime += task.getTurnaroundTime();
            totalResponseTime += task.getResponseTime();
            totalBurstTime += task.getBurstTime();
        }
        
        int n = completedTasks.size();
        
        metrics.setAverageWaitingTime(totalWaitingTime / n);
        metrics.setAverageTurnaroundTime(totalTurnaroundTime / n);
        metrics.setAverageResponseTime(totalResponseTime / n);
        metrics.setCpuUtilization((totalBurstTime / (totalTime * numberOfCores)) * 100);
        metrics.setThroughput((double) n / totalTime);
        metrics.setTotalTasks(n);
        metrics.setTotalTime(totalTime);
        metrics.setContextSwitches(contextSwitches);
        
        return metrics;
    }
    
    /**
     * Create deep copies of tasks
     */
    private ArrayList<Task> copyTasks(ArrayList<Task> tasks) {
        ArrayList<Task> copies = new ArrayList<>();
        for (Task task : tasks) {
            copies.add(new Task(task));
        }
        return copies;
    }
    
    public int getNumberOfCores() {
        return numberOfCores;
    }
    
    public void setNumberOfCores(int numberOfCores) {
        this.numberOfCores = Math.max(1, Math.min(numberOfCores, 8));
    }
}
