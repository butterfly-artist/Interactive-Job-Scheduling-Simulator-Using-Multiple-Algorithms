# CPU Scheduling Algorithms - Detailed Explanation

## Table of Contents
1. [FCFS (First-Come, First-Served)](#fcfs)
2. [SJF (Shortest Job First)](#sjf)
3. [Priority Scheduling](#priority-scheduling)
4. [Round Robin](#round-robin)
5. [SRTF (Shortest Remaining Time First)](#srtf)
6. [Priority with Aging](#priority-with-aging)

---

## FCFS (First-Come, First-Served)

### Overview
FCFS is the simplest CPU scheduling algorithm. Tasks are executed in the order they arrive in the ready queue.

### Characteristics
- **Type**: Non-preemptive
- **Selection Criteria**: Arrival time (earliest first)
- **Data Structure**: Queue (FIFO)
- **Time Complexity**: O(n log n) for sorting + O(n) for execution

### Algorithm Steps
1. Sort all tasks by arrival time
2. Execute tasks in order
3. If CPU is idle, wait for next task arrival
4. No interruption once a task starts

### Advantages
✅ Simple to understand and implement  
✅ Fair in terms of arrival order  
✅ No starvation  
✅ Low overhead (no context switching)

### Disadvantages
❌ Convoy effect (short tasks wait for long tasks)  
❌ Poor average waiting time  
❌ Not suitable for time-sharing systems  
❌ No prioritization

### Example
```
Tasks: P1(AT=0, BT=8), P2(AT=1, BT=4), P3(AT=2, BT=2)

Execution Order: P1 → P2 → P3
Gantt Chart: |--P1--|--P2--|--P3--|
Time:        0      8      12     14

Waiting Times: P1=0, P2=7, P3=10
Average WT: 5.67
```

### Best Use Cases
- Batch processing systems
- Non-interactive workloads
- When simplicity is priority

---

## SJF (Shortest Job First)

### Overview
SJF selects the task with the shortest burst time from the ready queue. It provides optimal average waiting time.

### Characteristics
- **Type**: Non-preemptive
- **Selection Criteria**: Burst time (shortest first)
- **Data Structure**: Priority queue or sorted list
- **Time Complexity**: O(n²) worst case

### Algorithm Steps
1. Add all arrived tasks to ready queue
2. Select task with minimum burst time
3. Execute task to completion
4. Repeat until all tasks complete

### Advantages
✅ Optimal average waiting time  
✅ Better throughput than FCFS  
✅ Reduces average turnaround time

### Disadvantages
❌ Starvation possible for long tasks  
❌ Requires burst time prediction  
❌ Not practical for interactive systems  
❌ Difficult to know burst time in advance

### Example
```
Tasks: P1(AT=0, BT=8), P2(AT=1, BT=4), P3(AT=2, BT=2)

Execution Order: P1 → P3 → P2
Gantt Chart: |--P1--|--P3--|--P2--|
Time:        0      8      10     14

Waiting Times: P1=0, P3=6, P2=9
Average WT: 5.0 (better than FCFS!)
```

### Best Use Cases
- Batch systems with known burst times
- Minimizing average waiting time
- Non-real-time systems

---

## Priority Scheduling

### Overview
Each task is assigned a priority. The CPU executes the highest priority task first.

### Characteristics
- **Type**: Non-preemptive (in our implementation)
- **Selection Criteria**: Priority value (lower number = higher priority)
- **Data Structure**: Priority queue
- **Time Complexity**: O(n²) worst case

### Algorithm Steps
1. Add all arrived tasks to ready queue
2. Select task with highest priority (lowest number)
3. Execute task to completion
4. If priorities are equal, use FCFS

### Advantages
✅ Important tasks execute first  
✅ Flexible prioritization  
✅ Good for real-time systems

### Disadvantages
❌ Starvation of low-priority tasks  
❌ Priority inversion possible  
❌ Requires priority assignment mechanism

### Example
```
Tasks: P1(AT=0, BT=4, P=3), P2(AT=1, BT=3, P=1), P3(AT=2, BT=2, P=2)

Execution Order: P1 → P2 → P3
Gantt Chart: |--P1--|--P2--|--P3--|
Time:        0      4      7      9

Note: P2 has highest priority (1), but arrives after P1 starts
```

### Best Use Cases
- Real-time systems
- Systems with task importance hierarchy
- When certain processes need preference

---

## Round Robin

### Overview
Round Robin is a preemptive algorithm that assigns a fixed time quantum to each task in circular order.

### Characteristics
- **Type**: Preemptive
- **Selection Criteria**: Circular queue with time quantum
- **Data Structure**: Circular queue
- **Time Complexity**: O(n × total_time / quantum)

### Algorithm Steps
1. Maintain a circular ready queue
2. Assign time quantum to each task
3. Execute task for quantum or until completion
4. If not complete, move to end of queue
5. Context switch to next task

### Advantages
✅ Fair allocation of CPU time  
✅ Good response time  
✅ No starvation  
✅ Suitable for time-sharing systems

### Disadvantages
❌ Higher context switching overhead  
❌ Performance depends on quantum size  
❌ Average waiting time often high  
❌ Not optimal for varying burst times

### Time Quantum Selection
- **Too small**: Excessive context switching
- **Too large**: Degrades to FCFS
- **Optimal**: 10-100ms in practice

### Example
```
Tasks: P1(AT=0, BT=8), P2(AT=1, BT=4), P3(AT=2, BT=2)
Time Quantum: 2

Execution: P1(2) → P2(2) → P3(2) → P1(2) → P2(2) → P1(2) → P1(2)
Gantt Chart: |P1|P2|P3|P1|P2|P1|P1|
Time:        0  2  4  6  8  10 12 14

Context Switches: 6
```

### Best Use Cases
- Time-sharing systems
- Interactive systems
- Fair resource allocation needed

---

## SRTF (Shortest Remaining Time First)

### Overview
SRTF is the preemptive version of SJF. It always executes the task with the shortest remaining time.

### Characteristics
- **Type**: Preemptive
- **Selection Criteria**: Remaining burst time (shortest first)
- **Data Structure**: Priority queue (updated continuously)
- **Time Complexity**: O(n × total_time)

### Algorithm Steps
1. At each time unit, check for new arrivals
2. Select task with shortest remaining time
3. Execute for one time unit
4. Update remaining times
5. Repeat until all tasks complete

### Advantages
✅ Optimal average waiting time (preemptive)  
✅ Better response time than SJF  
✅ Adapts to new arrivals

### Disadvantages
❌ High context switching overhead  
❌ Starvation possible for long tasks  
❌ Requires continuous monitoring  
❌ Complex implementation

### Example
```
Tasks: P1(AT=0, BT=8), P2(AT=1, BT=4), P3(AT=2, BT=2)

Time 0-1: P1 executes (RT: P1=7)
Time 1-2: P2 arrives, P2 executes (RT: P1=7, P2=3)
Time 2-4: P3 arrives, P3 executes (RT: P1=7, P2=3, P3=0)
Time 4-8: P2 executes (RT: P1=7, P2=0)
Time 8-15: P1 executes (RT: P1=0)

Gantt Chart: |P1|P2|P3|P2|P1|
Time:        0  1  2  4  8  15
```

### Best Use Cases
- Systems requiring optimal average waiting time
- When preemption is acceptable
- Dynamic workload environments

---

## Priority with Aging

### Overview
An enhancement to priority scheduling that prevents starvation by gradually increasing the priority of waiting tasks.

### Characteristics
- **Type**: Non-preemptive with dynamic priority
- **Selection Criteria**: Priority with aging adjustment
- **Data Structure**: Priority queue with aging mechanism
- **Time Complexity**: O(n²) with aging overhead

### Algorithm Steps
1. Add arrived tasks to ready queue
2. Increment waiting period for all waiting tasks
3. Apply aging: if waiting period ≥ threshold, increase priority
4. Select highest priority task
5. Execute to completion
6. Reset waiting period for selected task

### Aging Mechanism
```java
if (task.getWaitingPeriod() >= agingThreshold) {
    task.applyAging(1);  // Decrease priority number (increase priority)
    task.resetWaitingPeriod();
}
```

### Advantages
✅ Prevents starvation  
✅ Maintains priority-based execution  
✅ Fair to all tasks eventually  
✅ Configurable aging rate

### Disadvantages
❌ More complex than basic priority  
❌ Overhead of tracking waiting periods  
❌ Aging parameters need tuning

### Example
```
Tasks: P1(AT=0, BT=4, P=5), P2(AT=1, BT=3, P=2), P3(AT=2, BT=2, P=1)
Aging Threshold: 3

Time 0-4: P1 executes (no other tasks)
Time 4-7: P3 executes (highest priority)
Time 7-10: P2 executes

Without aging: P1 might starve if high-priority tasks keep arriving
With aging: P1's priority increases after waiting 3 time units
```

### Best Use Cases
- Systems requiring both priority and fairness
- Long-running systems
- Preventing indefinite postponement

---

## Comparison Table

| Algorithm | Type | Avg WT | Starvation | Context Switch | Complexity |
|-----------|------|--------|------------|----------------|------------|
| FCFS | Non-preemptive | High | No | Low | O(n log n) |
| SJF | Non-preemptive | Optimal | Yes | Low | O(n²) |
| Priority | Non-preemptive | Varies | Yes | Low | O(n²) |
| Round Robin | Preemptive | Medium | No | High | O(n×t/q) |
| SRTF | Preemptive | Optimal | Yes | High | O(n×t) |
| Priority+Aging | Non-preemptive | Varies | No | Low | O(n²) |

---

## Performance Metrics Explained

### Waiting Time (WT)
Time a task spends in the ready queue before execution.
```
WT = Turnaround Time - Burst Time
```

### Turnaround Time (TAT)
Total time from arrival to completion.
```
TAT = Completion Time - Arrival Time
```

### Response Time (RT)
Time from arrival to first execution.
```
RT = First Execution Time - Arrival Time
```

### CPU Utilization
Percentage of time CPU is busy.
```
CPU Utilization = (Total Burst Time / Total Time) × 100
```

### Throughput
Number of tasks completed per time unit.
```
Throughput = Number of Tasks / Total Time
```

### Context Switches
Number of times CPU switches between tasks.
- Lower is better (less overhead)
- Unavoidable in preemptive algorithms

---

## Choosing the Right Algorithm

### For Batch Systems
- **FCFS**: Simple workloads
- **SJF**: Known burst times, minimize waiting

### For Interactive Systems
- **Round Robin**: Fair time-sharing
- **Priority**: Important tasks first

### For Real-Time Systems
- **Priority**: Deadline-critical tasks
- **Priority with Aging**: Prevent starvation

### For General Purpose
- **SRTF**: Optimal average waiting time
- **Round Robin**: Good response time

---

## Implementation Notes

### ArrayList Usage
All algorithms use `ArrayList<Task>` for:
- Task storage and management
- Ready queue implementation
- Completed task tracking

### Custom Sorting
```java
// Sort by arrival time
tasks.sort(Comparator.comparingInt(Task::getArrivalTime));

// Sort by burst time
tasks.sort(Comparator.comparingInt(Task::getBurstTime));

// Sort by priority
tasks.sort(Comparator.comparingInt(Task::getPriority));
```

### State Management
Tasks transition through states:
```
NEW → READY → RUNNING → COMPLETED
```

---

## Further Reading

- Operating System Concepts (Silberschatz, Galvin, Gagne)
- Modern Operating Systems (Andrew S. Tanenbaum)
- Operating Systems: Three Easy Pieces (Remzi H. Arpaci-Dusseau)

---

*This document provides comprehensive details on all implemented scheduling algorithms.*
