package scheduler;

import model.*;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * Main scheduler class that implements all CPU scheduling algorithms
 */
public class Scheduler {
    
    /**
     * First-Come, First-Served (FCFS) - Non-preemptive
     * Tasks are executed in the order they arrive
     */
    public SchedulingResult scheduleFCFS(ArrayList<Task> tasks) {
        SchedulingResult result = new SchedulingResult("FCFS (First-Come, First-Served)");
        ArrayList<Task> tasksCopy = copyTasks(tasks);
        
        // Sort by arrival time
        tasksCopy.sort(Comparator.comparingInt(Task::getArrivalTime));
        
        int currentTime = 0;
        int contextSwitches = 0;
        
        for (Task task : tasksCopy) {
            // If CPU is idle, jump to next arrival
            if (currentTime < task.getArrivalTime()) {
                currentTime = task.getArrivalTime();
            }
            
            // Set start time and execute
            task.setStartTime(currentTime);
            task.setState(Task.TaskState.RUNNING);
            
            int endTime = currentTime + task.getBurstTime();
            result.addGanttEntry(task.getTaskId(), task.getTaskName(), currentTime, endTime, task.getColor());
            
            // Update task metrics
            task.setCompletionTime(endTime);
            task.setState(Task.TaskState.COMPLETED);
            result.addCompletedTask(task);
            
            currentTime = endTime;
            contextSwitches++;
        }
        
        result.setTotalTime(currentTime);
        result.setMetrics(calculateMetrics(result.getCompletedTasks(), currentTime, contextSwitches - 1));
        
        return result;
    }
    
    /**
     * Shortest Job First (SJF) - Non-preemptive
     * Always select the task with shortest burst time from ready queue
     */
    public SchedulingResult scheduleSJF(ArrayList<Task> tasks) {
        SchedulingResult result = new SchedulingResult("SJF (Shortest Job First)");
        ArrayList<Task> tasksCopy = copyTasks(tasks);
        ArrayList<Task> readyQueue = new ArrayList<>();
        ArrayList<Task> completed = new ArrayList<>();
        
        int currentTime = 0;
        int contextSwitches = 0;
        
        while (completed.size() < tasksCopy.size()) {
            // Add all tasks that have arrived to ready queue
            for (Task task : tasksCopy) {
                if (task.getArrivalTime() <= currentTime && 
                    task.getState() == Task.TaskState.NEW) {
                    task.setState(Task.TaskState.READY);
                    readyQueue.add(task);
                }
            }
            
            if (readyQueue.isEmpty()) {
                // CPU idle - jump to next arrival
                int nextArrival = Integer.MAX_VALUE;
                for (Task task : tasksCopy) {
                    if (task.getState() == Task.TaskState.NEW) {
                        nextArrival = Math.min(nextArrival, task.getArrivalTime());
                    }
                }
                currentTime = nextArrival;
                continue;
            }
            
            // Select task with shortest burst time
            Task selectedTask = readyQueue.get(0);
            for (Task task : readyQueue) {
                if (task.getBurstTime() < selectedTask.getBurstTime()) {
                    selectedTask = task;
                }
            }
            
            readyQueue.remove(selectedTask);
            
            // Execute task
            selectedTask.setStartTime(currentTime);
            selectedTask.setState(Task.TaskState.RUNNING);
            
            int endTime = currentTime + selectedTask.getBurstTime();
            result.addGanttEntry(selectedTask.getTaskId(), selectedTask.getTaskName(), 
                               currentTime, endTime, selectedTask.getColor());
            
            selectedTask.setCompletionTime(endTime);
            selectedTask.setState(Task.TaskState.COMPLETED);
            completed.add(selectedTask);
            
            currentTime = endTime;
            contextSwitches++;
        }
        
        result.setTotalTime(currentTime);
        result.setMetrics(calculateMetrics(completed, currentTime, contextSwitches - 1));
        
        for (Task task : completed) {
            result.addCompletedTask(task);
        }
        
        return result;
    }
    
    /**
     * Priority Scheduling - Non-preemptive
     * Lower priority number = higher priority
     */
    public SchedulingResult schedulePriority(ArrayList<Task> tasks) {
        SchedulingResult result = new SchedulingResult("Priority Scheduling (Non-Preemptive)");
        ArrayList<Task> tasksCopy = copyTasks(tasks);
        ArrayList<Task> readyQueue = new ArrayList<>();
        ArrayList<Task> completed = new ArrayList<>();
        
        int currentTime = 0;
        int contextSwitches = 0;
        
        while (completed.size() < tasksCopy.size()) {
            // Add arrived tasks to ready queue
            for (Task task : tasksCopy) {
                if (task.getArrivalTime() <= currentTime && 
                    task.getState() == Task.TaskState.NEW) {
                    task.setState(Task.TaskState.READY);
                    readyQueue.add(task);
                }
            }
            
            if (readyQueue.isEmpty()) {
                // CPU idle
                int nextArrival = Integer.MAX_VALUE;
                for (Task task : tasksCopy) {
                    if (task.getState() == Task.TaskState.NEW) {
                        nextArrival = Math.min(nextArrival, task.getArrivalTime());
                    }
                }
                currentTime = nextArrival;
                continue;
            }
            
            // Select highest priority task (lowest priority number)
            Task selectedTask = readyQueue.get(0);
            for (Task task : readyQueue) {
                if (task.getPriority() < selectedTask.getPriority()) {
                    selectedTask = task;
                } else if (task.getPriority() == selectedTask.getPriority() && 
                          task.getArrivalTime() < selectedTask.getArrivalTime()) {
                    selectedTask = task;
                }
            }
            
            readyQueue.remove(selectedTask);
            
            // Execute task
            selectedTask.setStartTime(currentTime);
            selectedTask.setState(Task.TaskState.RUNNING);
            
            int endTime = currentTime + selectedTask.getBurstTime();
            result.addGanttEntry(selectedTask.getTaskId(), selectedTask.getTaskName(), 
                               currentTime, endTime, selectedTask.getColor());
            
            selectedTask.setCompletionTime(endTime);
            selectedTask.setState(Task.TaskState.COMPLETED);
            completed.add(selectedTask);
            
            currentTime = endTime;
            contextSwitches++;
        }
        
        result.setTotalTime(currentTime);
        result.setMetrics(calculateMetrics(completed, currentTime, contextSwitches - 1));
        
        for (Task task : completed) {
            result.addCompletedTask(task);
        }
        
        return result;
    }
    
    /**
     * Round Robin - Preemptive with time quantum
     */
    public SchedulingResult scheduleRoundRobin(ArrayList<Task> tasks, int timeQuantum) {
        SchedulingResult result = new SchedulingResult("Round Robin (TQ=" + timeQuantum + ")");
        ArrayList<Task> tasksCopy = copyTasks(tasks);
        ArrayList<Task> readyQueue = new ArrayList<>();
        ArrayList<Task> completed = new ArrayList<>();
        
        int currentTime = 0;
        int contextSwitches = 0;
        Task currentTask = null;
        
        // Sort by arrival time initially
        tasksCopy.sort(Comparator.comparingInt(Task::getArrivalTime));
        
        int taskIndex = 0;
        
        while (completed.size() < tasksCopy.size()) {
            // Add newly arrived tasks to ready queue
            while (taskIndex < tasksCopy.size() && 
                   tasksCopy.get(taskIndex).getArrivalTime() <= currentTime) {
                Task task = tasksCopy.get(taskIndex);
                task.setState(Task.TaskState.READY);
                readyQueue.add(task);
                taskIndex++;
            }
            
            if (readyQueue.isEmpty()) {
                // CPU idle
                if (taskIndex < tasksCopy.size()) {
                    currentTime = tasksCopy.get(taskIndex).getArrivalTime();
                }
                continue;
            }
            
            // Get next task from ready queue
            currentTask = readyQueue.remove(0);
            currentTask.setState(Task.TaskState.RUNNING);
            
            if (!currentTask.hasStarted()) {
                currentTask.setStartTime(currentTime);
                currentTask.setHasStarted(true);
            }
            
            // Execute for time quantum or remaining time
            int executeTime = Math.min(timeQuantum, currentTask.getRemainingTime());
            int startTime = currentTime;
            
            for (int i = 0; i < executeTime; i++) {
                currentTask.execute();
                currentTime++;
                
                // Check for new arrivals during execution
                while (taskIndex < tasksCopy.size() && 
                       tasksCopy.get(taskIndex).getArrivalTime() <= currentTime) {
                    Task newTask = tasksCopy.get(taskIndex);
                    newTask.setState(Task.TaskState.READY);
                    readyQueue.add(newTask);
                    taskIndex++;
                }
            }
            
            result.addGanttEntry(currentTask.getTaskId(), currentTask.getTaskName(), 
                               startTime, currentTime, currentTask.getColor());
            contextSwitches++;
            
            // Check if task is completed
            if (currentTask.isCompleted()) {
                currentTask.setCompletionTime(currentTime);
                currentTask.setState(Task.TaskState.COMPLETED);
                completed.add(currentTask);
            } else {
                // Put back in ready queue
                currentTask.setState(Task.TaskState.READY);
                readyQueue.add(currentTask);
            }
        }
        
        result.setTotalTime(currentTime);
        result.setMetrics(calculateMetrics(completed, currentTime, contextSwitches - 1));
        
        for (Task task : completed) {
            result.addCompletedTask(task);
        }
        
        return result;
    }
    
    /**
     * Shortest Remaining Time First (SRTF) - Preemptive SJF
     */
    public SchedulingResult scheduleSRTF(ArrayList<Task> tasks) {
        SchedulingResult result = new SchedulingResult("SRTF (Shortest Remaining Time First)");
        ArrayList<Task> tasksCopy = copyTasks(tasks);
        ArrayList<Task> readyQueue = new ArrayList<>();
        ArrayList<Task> completed = new ArrayList<>();
        
        int currentTime = 0;
        int contextSwitches = 0;
        String lastTaskId = null;
        int lastStartTime = 0;
        
        while (completed.size() < tasksCopy.size()) {
            // Add arrived tasks to ready queue
            for (Task task : tasksCopy) {
                if (task.getArrivalTime() <= currentTime && 
                    task.getState() == Task.TaskState.NEW) {
                    task.setState(Task.TaskState.READY);
                    readyQueue.add(task);
                }
            }
            
            if (readyQueue.isEmpty()) {
                // CPU idle
                int nextArrival = Integer.MAX_VALUE;
                for (Task task : tasksCopy) {
                    if (task.getState() == Task.TaskState.NEW) {
                        nextArrival = Math.min(nextArrival, task.getArrivalTime());
                    }
                }
                currentTime = nextArrival;
                continue;
            }
            
            // Select task with shortest remaining time
            Task selectedTask = readyQueue.get(0);
            for (Task task : readyQueue) {
                if (task.getRemainingTime() < selectedTask.getRemainingTime()) {
                    selectedTask = task;
                } else if (task.getRemainingTime() == selectedTask.getRemainingTime() &&
                          task.getArrivalTime() < selectedTask.getArrivalTime()) {
                    selectedTask = task;
                }
            }
            
            // Check for context switch
            if (lastTaskId != null && !lastTaskId.equals(selectedTask.getTaskId())) {
                contextSwitches++;
            }
            
            if (!selectedTask.hasStarted()) {
                selectedTask.setStartTime(currentTime);
                selectedTask.setHasStarted(true);
            }
            
            selectedTask.setState(Task.TaskState.RUNNING);
            
            // Execute for 1 time unit
            selectedTask.execute();
            
            // Add to Gantt chart (merge consecutive entries for same task)
            if (lastTaskId != null && lastTaskId.equals(selectedTask.getTaskId())) {
                // Continue execution - will be added when task changes
            } else {
                // New task execution
                if (lastTaskId != null) {
                    // Close previous entry
                    Task prevTask = findTaskById(tasksCopy, lastTaskId);
                    if (prevTask != null) {
                        result.addGanttEntry(prevTask.getTaskId(), prevTask.getTaskName(), 
                                           lastStartTime, currentTime, prevTask.getColor());
                    }
                }
                lastStartTime = currentTime;
                lastTaskId = selectedTask.getTaskId();
            }
            
            currentTime++;
            
            // Check if task completed
            if (selectedTask.isCompleted()) {
                selectedTask.setCompletionTime(currentTime);
                selectedTask.setState(Task.TaskState.COMPLETED);
                completed.add(selectedTask);
                readyQueue.remove(selectedTask);
                
                // Add final Gantt entry
                result.addGanttEntry(selectedTask.getTaskId(), selectedTask.getTaskName(), 
                                   lastStartTime, currentTime, selectedTask.getColor());
                lastTaskId = null;
            }
        }
        
        result.setTotalTime(currentTime);
        result.setMetrics(calculateMetrics(completed, currentTime, contextSwitches));
        
        for (Task task : completed) {
            result.addCompletedTask(task);
        }
        
        return result;
    }
    
    /**
     * Priority Scheduling with Aging - Prevents starvation
     */
    public SchedulingResult schedulePriorityWithAging(ArrayList<Task> tasks, int agingThreshold) {
        SchedulingResult result = new SchedulingResult("Priority with Aging (Threshold=" + agingThreshold + ")");
        ArrayList<Task> tasksCopy = copyTasks(tasks);
        ArrayList<Task> readyQueue = new ArrayList<>();
        ArrayList<Task> completed = new ArrayList<>();
        
        int currentTime = 0;
        int contextSwitches = 0;
        
        while (completed.size() < tasksCopy.size()) {
            // Add arrived tasks to ready queue
            for (Task task : tasksCopy) {
                if (task.getArrivalTime() <= currentTime && 
                    task.getState() == Task.TaskState.NEW) {
                    task.setState(Task.TaskState.READY);
                    readyQueue.add(task);
                }
            }
            
            if (readyQueue.isEmpty()) {
                // CPU idle
                int nextArrival = Integer.MAX_VALUE;
                for (Task task : tasksCopy) {
                    if (task.getState() == Task.TaskState.NEW) {
                        nextArrival = Math.min(nextArrival, task.getArrivalTime());
                    }
                }
                currentTime = nextArrival;
                continue;
            }
            
            // Apply aging to waiting tasks
            for (Task task : readyQueue) {
                task.incrementWaitingPeriod();
                if (task.getWaitingPeriod() >= agingThreshold) {
                    task.applyAging(1);
                }
            }
            
            // Select highest priority task
            Task selectedTask = readyQueue.get(0);
            for (Task task : readyQueue) {
                if (task.getPriority() < selectedTask.getPriority()) {
                    selectedTask = task;
                } else if (task.getPriority() == selectedTask.getPriority() && 
                          task.getArrivalTime() < selectedTask.getArrivalTime()) {
                    selectedTask = task;
                }
            }
            
            readyQueue.remove(selectedTask);
            
            // Execute task
            selectedTask.setStartTime(currentTime);
            selectedTask.setState(Task.TaskState.RUNNING);
            
            int endTime = currentTime + selectedTask.getBurstTime();
            result.addGanttEntry(selectedTask.getTaskId(), selectedTask.getTaskName(), 
                               currentTime, endTime, selectedTask.getColor());
            
            selectedTask.setCompletionTime(endTime);
            selectedTask.setState(Task.TaskState.COMPLETED);
            completed.add(selectedTask);
            
            currentTime = endTime;
            contextSwitches++;
        }
        
        result.setTotalTime(currentTime);
        result.setMetrics(calculateMetrics(completed, currentTime, contextSwitches - 1));
        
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
        metrics.setCpuUtilization((totalBurstTime / totalTime) * 100);
        metrics.setThroughput((double) n / totalTime);
        metrics.setTotalTasks(n);
        metrics.setTotalTime(totalTime);
        metrics.setContextSwitches(contextSwitches);
        
        return metrics;
    }
    
    /**
     * Create deep copies of tasks for simulation
     */
    private ArrayList<Task> copyTasks(ArrayList<Task> tasks) {
        ArrayList<Task> copies = new ArrayList<>();
        for (Task task : tasks) {
            copies.add(new Task(task));
        }
        return copies;
    }
    
    /**
     * Find task by ID
     */
    private Task findTaskById(ArrayList<Task> tasks, String taskId) {
        for (Task task : tasks) {
            if (task.getTaskId().equals(taskId)) {
                return task;
            }
        }
        return null;
    }
}
