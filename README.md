# Interactive Job Scheduling Simulator

A comprehensive Java desktop application that visually demonstrates how multiple CPU scheduling algorithms work, featuring an intuitive GUI and dynamic task execution simulation.

## 🎯 Project Overview

This application provides a complete interactive environment for understanding and comparing various CPU scheduling algorithms used in operating systems. It emphasizes core concepts such as preemption, non-preemption, starvation prevention, aging, and dynamic task arrival.

## ✨ Features

### Core Scheduling Algorithms
- **FCFS (First-Come, First-Served)** - Non-preemptive, arrival-order based
- **SJF (Shortest Job First)** - Non-preemptive, shortest burst time priority
- **Priority Scheduling** - Non-preemptive with custom priority levels
- **Round Robin** - Preemptive with configurable time quantum
- **SRTF (Shortest Remaining Time First)** - Preemptive SJF variant
- **Priority with Aging** - Prevents starvation through dynamic priority adjustment

### Advanced Features
- **Multi-Core Simulation** - Simulate 1-8 CPU cores running tasks in parallel
- **Real-Time Visualization** - Dynamic Gantt chart rendering with color-coded tasks
- **Performance Metrics** - Comprehensive analysis including:
  - Average Waiting Time
  - Average Turnaround Time
  - Average Response Time
  - CPU Utilization
  - Throughput
  - Context Switches
- **Algorithm Comparison** - Side-by-side performance comparison of all algorithms
- **Export Functionality** - Save simulation results to text files
- **Sample Task Sets** - Pre-loaded examples for quick testing

## 🏗️ Architecture

### Project Structure
```
JobSchedulingSimulator/
├── src/
│   ├── model/
│   │   ├── Task.java                  # Task/Process representation
│   │   ├── SchedulingResult.java      # Simulation results container
│   │   └── PerformanceMetrics.java    # Performance metrics data
│   ├── scheduler/
│   │   ├── Scheduler.java             # Single-core algorithms
│   │   └── MultiCoreScheduler.java    # Multi-core algorithms
│   └── gui/
│       ├── MainWindow.java            # Main application window
│       ├── TaskInputPanel.java        # Task input interface
│       ├── GanttChartPanel.java       # Gantt chart visualization
│       ├── MetricsPanel.java          # Performance metrics display
│       ├── ComparisonPanel.java       # Algorithm comparison view
│       └── MultiCoreWindow.java       # Multi-core simulation window
└── README.md
```

### Key Components

#### Task Class
- Stores all task attributes (arrival time, burst time, priority)
- Tracks state transitions (NEW → READY → RUNNING → COMPLETED)
- Maintains timing metrics (waiting time, turnaround time, response time)
- Implements aging mechanism for starvation prevention

#### Scheduler Class
- Implements all six scheduling algorithms
- Uses ArrayList as the primary data structure
- Custom sorting logic for task selection
- Generates Gantt chart entries and performance metrics

#### GUI Components
- **TaskInputPanel**: Add, remove, and manage tasks
- **GanttChartPanel**: Custom-drawn timeline visualization
- **MetricsPanel**: Detailed performance statistics
- **ComparisonPanel**: Multi-algorithm comparison table

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Java IDE (Eclipse, IntelliJ IDEA, NetBeans, or VS Code with Java extensions)

### Compilation

#### Using Command Line
```bash
# Navigate to the src directory
cd JobSchedulingSimulator/src

# Compile all Java files
javac model/*.java scheduler/*.java gui/*.java

# Run the application
java gui.MainWindow
```

#### Using an IDE
1. Import the project into your IDE
2. Ensure the `src` folder is marked as the source root
3. Run `gui.MainWindow.java` as the main class

### Running Multi-Core Simulation
From the main window, you can access the multi-core simulator through the menu or by creating a separate launcher:
```java
java gui.MultiCoreWindow
```

## 📖 Usage Guide

### Basic Workflow

1. **Add Tasks**
   - Enter task details (name, arrival time, burst time, priority)
   - Click "Add Task" to add to the task list
   - Use "Load Sample" for pre-configured examples

2. **Select Algorithm**
   - Choose from the dropdown menu
   - Configure parameters (time quantum for RR, aging threshold for Priority with Aging)

3. **Run Simulation**
   - Click "Run Simulation" to execute the selected algorithm
   - View the Gantt chart visualization
   - Analyze performance metrics in the Metrics tab

4. **Compare Algorithms**
   - Click "Compare All Algorithms" to run all algorithms on the same task set
   - View side-by-side comparison in the Comparison tab

5. **Export Results**
   - Click "Export Results" to save the current simulation to a file

### Understanding the Gantt Chart
- Each colored block represents a task execution
- The x-axis shows time units
- Task names are displayed within blocks
- Timeline markers show start/end times

### Interpreting Metrics

- **Waiting Time**: Time spent in ready queue before execution
- **Turnaround Time**: Total time from arrival to completion
- **Response Time**: Time from arrival to first execution
- **CPU Utilization**: Percentage of time CPU is busy
- **Throughput**: Number of tasks completed per time unit
- **Context Switches**: Number of times CPU switches between tasks

## 🔬 Algorithm Details

### FCFS (First-Come, First-Served)
- **Type**: Non-preemptive
- **Selection**: Arrival order
- **Pros**: Simple, fair in order
- **Cons**: Convoy effect, poor average waiting time

### SJF (Shortest Job First)
- **Type**: Non-preemptive
- **Selection**: Shortest burst time
- **Pros**: Optimal average waiting time
- **Cons**: Starvation possible, requires burst time knowledge

### Priority Scheduling
- **Type**: Non-preemptive
- **Selection**: Highest priority (lowest number)
- **Pros**: Important tasks execute first
- **Cons**: Starvation of low-priority tasks

### Round Robin
- **Type**: Preemptive
- **Selection**: Cyclic with time quantum
- **Pros**: Fair, good response time
- **Cons**: Higher context switches, quantum selection critical

### SRTF (Shortest Remaining Time First)
- **Type**: Preemptive
- **Selection**: Shortest remaining time
- **Pros**: Better average waiting time than SJF
- **Cons**: More context switches, starvation possible

### Priority with Aging
- **Type**: Non-preemptive with dynamic priority
- **Selection**: Priority with aging mechanism
- **Pros**: Prevents starvation
- **Cons**: More complex implementation

## 🎓 Educational Value

This simulator demonstrates key OS concepts:

1. **Process State Transitions**: NEW → READY → RUNNING → COMPLETED
2. **Preemption vs Non-Preemption**: Compare algorithm behaviors
3. **Starvation Prevention**: Aging mechanism in action
4. **Performance Trade-offs**: Compare metrics across algorithms
5. **Multi-Core Scheduling**: Parallel task execution
6. **Context Switching**: Impact on performance

## 🛠️ Technical Implementation

### Data Structures
- **ArrayList**: Primary data structure for task management
- **Custom Comparators**: For sorting tasks by various criteria
- **State Pattern**: Task state management

### Time Complexity Analysis
- **FCFS**: O(n log n) for sorting + O(n) for execution = O(n log n)
- **SJF**: O(n²) worst case for selection
- **Priority**: O(n²) worst case for selection
- **Round Robin**: O(n × total_time / quantum)
- **SRTF**: O(n × total_time) for continuous checking
- **Priority with Aging**: O(n²) with aging overhead

### Design Patterns Used
- **Model-View-Controller (MVC)**: Separation of concerns
- **Observer Pattern**: GUI updates on data changes
- **Strategy Pattern**: Interchangeable scheduling algorithms
- **Factory Pattern**: Task and result creation

## 🎨 GUI Design

The application uses Java Swing with:
- **BorderLayout** and **GridBagLayout** for flexible layouts
- **Custom painting** for Gantt chart visualization
- **JTable** for tabular data display
- **JSplitPane** for resizable panels
- **Color coding** for visual task distinction

## 📊 Sample Output

```
═══════════════════════════════════════════════════════════
  Algorithm: FCFS (First-Come, First-Served)
═══════════════════════════════════════════════════════════
  Average Waiting Time:      5.40 time units
  Average Turnaround Time:   11.20 time units
  Average Response Time:     5.40 time units
  CPU Utilization:           96.67%
  Throughput:                0.1667 tasks/unit
  Context Switches:          4
  Total Time:                30 time units
═══════════════════════════════════════════════════════════
```

## 🔧 Customization

### Adding New Algorithms
1. Add method to `Scheduler.java`
2. Follow the pattern of existing algorithms
3. Return a `SchedulingResult` object
4. Update GUI dropdown in `MainWindow.java`

### Modifying Task Attributes
1. Add fields to `Task.java`
2. Update constructor and getters/setters
3. Modify `TaskInputPanel.java` for input
4. Update table columns in relevant panels

## 🐛 Troubleshooting

### Common Issues

**Issue**: Gantt chart not displaying
- **Solution**: Ensure tasks have been added and simulation has been run

**Issue**: Metrics showing zero
- **Solution**: Check that tasks have valid burst times and arrival times

**Issue**: Application won't compile
- **Solution**: Verify all files are in correct package directories

## 📝 Future Enhancements

Potential improvements:
- [ ] Animated step-by-step execution
- [ ] PDF export with charts
- [ ] Save/load task scenarios
- [ ] Multilevel queue scheduling
- [ ] Real-time priority adjustment visualization
- [ ] Deadline-based scheduling algorithms
- [ ] Network-based distributed scheduling

## 👥 Contributing

This is an educational project. Feel free to:
- Add new scheduling algorithms
- Improve visualizations
- Enhance performance metrics
- Add unit tests
- Improve documentation

## 📄 License

This project is created for educational purposes. Feel free to use, modify, and distribute for learning and teaching.

## 🙏 Acknowledgments

This simulator was built to demonstrate:
- Operating System scheduling concepts
- Java GUI programming with Swing
- Data structure usage (ArrayList)
- Object-oriented design principles
- Software engineering best practices

## 📧 Support

For questions or issues:
1. Review this README thoroughly
2. Check the code comments for implementation details
3. Experiment with different task sets and algorithms
4. Compare results to understand algorithm behavior

---

**Built with ❤️ for Operating Systems education**

*Version 1.0 - Complete Implementation*
