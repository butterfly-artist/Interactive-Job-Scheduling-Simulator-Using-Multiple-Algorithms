# Project Structure Documentation

## Directory Layout

```
JobSchedulingSimulator/
│
├── src/                          # Source code directory
│   ├── model/                    # Data model classes
│   │   ├── Task.java            # Task/Process representation
│   │   ├── SchedulingResult.java # Simulation results container
│   │   └── PerformanceMetrics.java # Performance metrics data
│   │
│   ├── scheduler/               # Scheduling algorithm implementations
│   │   ├── Scheduler.java       # Single-core scheduling algorithms
│   │   └── MultiCoreScheduler.java # Multi-core scheduling algorithms
│   │
│   └── gui/                     # Graphical user interface
│       ├── MainWindow.java      # Main application window
│       ├── TaskInputPanel.java  # Task input interface
│       ├── GanttChartPanel.java # Gantt chart visualization
│       ├── MetricsPanel.java    # Performance metrics display
│       ├── ComparisonPanel.java # Algorithm comparison view
│       └── MultiCoreWindow.java # Multi-core simulation window
│
├── bin/                         # Compiled class files (generated)
│
├── README.md                    # Main project documentation
├── ALGORITHMS.md                # Detailed algorithm explanations
├── PROJECT_STRUCTURE.md         # This file
│
├── compile.bat                  # Windows compilation script
├── run.bat                      # Windows run script
├── compile.sh                   # Linux/Mac compilation script
└── run.sh                       # Linux/Mac run script
```

## Package Structure

### model Package
Contains all data model classes that represent the core entities of the simulation.

**Task.java**
- Represents a single process/task in the system
- Stores timing attributes (arrival, burst, remaining time)
- Tracks state transitions (NEW → READY → RUNNING → COMPLETED)
- Maintains performance metrics (waiting, turnaround, response time)
- Implements aging mechanism for priority scheduling
- Generates unique colors for visualization

**SchedulingResult.java**
- Container for simulation results
- Stores Gantt chart entries
- Maintains completed task list
- Holds performance metrics
- Inner class: GanttEntry for timeline visualization

**PerformanceMetrics.java**
- Stores calculated performance metrics
- Average waiting time
- Average turnaround time
- Average response time
- CPU utilization percentage
- Throughput (tasks per time unit)
- Context switch count

### scheduler Package
Contains all scheduling algorithm implementations.

**Scheduler.java**
- Implements 6 single-core scheduling algorithms:
  1. FCFS (First-Come, First-Served)
  2. SJF (Shortest Job First)
  3. Priority Scheduling
  4. Round Robin
  5. SRTF (Shortest Remaining Time First)
  6. Priority with Aging
- Uses ArrayList for task management
- Custom sorting logic for each algorithm
- Generates SchedulingResult objects
- Calculates performance metrics

**MultiCoreScheduler.java**
- Implements multi-core variants of algorithms
- Simulates 1-8 CPU cores
- Parallel task execution
- Core availability tracking
- Modified metrics calculation for multi-core

### gui Package
Contains all graphical user interface components.

**MainWindow.java**
- Main application window
- Menu bar (File, Simulation, Advanced, Help)
- Integrates all panels
- Handles user interactions
- Coordinates simulation execution
- Export functionality
- About and help dialogs

**TaskInputPanel.java**
- Task input form
- Task list table
- Add/Remove/Clear operations
- Sample task loading
- Input validation

**GanttChartPanel.java**
- Custom JPanel for Gantt chart drawing
- Timeline visualization
- Color-coded task blocks
- Time axis with markers
- Scrollable for long simulations

**MetricsPanel.java**
- Task details table
- Performance metrics summary
- Formatted output display
- Scrollable views

**ComparisonPanel.java**
- Side-by-side algorithm comparison
- Comparison table
- Multiple result storage
- Best value highlighting capability

**MultiCoreWindow.java**
- Separate window for multi-core simulation
- Core count configuration
- Multi-core specific controls
- Integrated visualization

## Class Relationships

```
MainWindow
    ├── TaskInputPanel
    ├── GanttChartPanel
    ├── MetricsPanel
    ├── ComparisonPanel
    └── uses → Scheduler

MultiCoreWindow
    ├── TaskInputPanel
    ├── GanttChartPanel
    ├── MetricsPanel
    └── uses → MultiCoreScheduler

Scheduler
    ├── uses → Task
    ├── creates → SchedulingResult
    └── creates → PerformanceMetrics

SchedulingResult
    ├── contains → GanttEntry[]
    ├── contains → Task[]
    └── contains → PerformanceMetrics

Task
    └── enum → TaskState
```

## Data Flow

```
1. User Input
   └→ TaskInputPanel
      └→ ArrayList<Task>

2. Algorithm Selection
   └→ MainWindow
      └→ Scheduler.scheduleXXX(tasks)

3. Simulation Execution
   └→ Scheduler
      ├→ Task copies created
      ├→ Algorithm logic applied
      └→ SchedulingResult generated

4. Visualization
   └→ SchedulingResult
      ├→ GanttChartPanel (timeline)
      ├→ MetricsPanel (statistics)
      └→ ComparisonPanel (comparison)

5. Export
   └→ SchedulingResult
      └→ Text file
```

## Key Design Patterns

### Model-View-Controller (MVC)
- **Model**: Task, SchedulingResult, PerformanceMetrics
- **View**: All GUI panels
- **Controller**: MainWindow, MultiCoreWindow

### Strategy Pattern
- Different scheduling algorithms as strategies
- Scheduler class provides uniform interface
- Easy to add new algorithms

### Observer Pattern
- GUI components observe data changes
- Automatic updates on simulation completion

### Factory Pattern
- Task creation with consistent initialization
- Result object creation

## Memory Management

### Task Copying
All algorithms create deep copies of tasks to avoid modifying original data:
```java
private ArrayList<Task> copyTasks(ArrayList<Task> tasks) {
    ArrayList<Task> copies = new ArrayList<>();
    for (Task task : tasks) {
        copies.add(new Task(task));
    }
    return copies;
}
```

### ArrayList Usage
- Dynamic sizing for variable task counts
- Efficient iteration for algorithm logic
- Custom sorting with Comparators
- No fixed size limitations

## Performance Considerations

### Time Complexity
- **FCFS**: O(n log n) - sorting dominates
- **SJF**: O(n²) - selection in each iteration
- **Priority**: O(n²) - similar to SJF
- **Round Robin**: O(n × t / q) - depends on time quantum
- **SRTF**: O(n × t) - continuous checking
- **Priority+Aging**: O(n²) - with aging overhead

### Space Complexity
All algorithms: O(n) for task storage and queues

### Optimization Opportunities
- Use PriorityQueue for SJF/Priority (O(n log n))
- Indexed data structures for faster lookups
- Caching of calculated metrics

## Extension Points

### Adding New Algorithms
1. Add method to Scheduler.java
2. Follow existing pattern:
   ```java
   public SchedulingResult scheduleNewAlgorithm(ArrayList<Task> tasks) {
       SchedulingResult result = new SchedulingResult("Algorithm Name");
       // Implementation
       return result;
   }
   ```
3. Update MainWindow algorithm dropdown
4. Add to comparison logic

### Adding Task Attributes
1. Add field to Task.java
2. Update constructor and getters/setters
3. Modify TaskInputPanel for input
4. Update table columns in panels
5. Adjust algorithm logic if needed

### Custom Visualizations
1. Extend GanttChartPanel
2. Override paintComponent()
3. Add new visualization panels
4. Integrate into MainWindow

## Build Process

### Compilation Steps
1. Create bin directory
2. Compile model classes
3. Compile scheduler classes
4. Compile gui classes
5. Resolve dependencies automatically

### Running
1. Set classpath to bin directory
2. Execute gui.MainWindow
3. Swing EDT handles GUI

## Testing Recommendations

### Unit Testing
- Test each algorithm independently
- Verify metrics calculations
- Test edge cases (empty tasks, single task)

### Integration Testing
- Test GUI interactions
- Verify data flow between components
- Test export functionality

### Performance Testing
- Large task sets (100+ tasks)
- Long burst times
- Multi-core with many cores

## Common Issues and Solutions

### Issue: ClassNotFoundException
**Solution**: Ensure bin directory is in classpath

### Issue: GUI not displaying
**Solution**: Check Swing EDT usage, verify Java version

### Issue: Incorrect metrics
**Solution**: Verify task copying, check calculation logic

### Issue: Gantt chart too wide
**Solution**: Scrollpane handles this automatically

## File Naming Conventions

- **Classes**: PascalCase (e.g., TaskInputPanel)
- **Methods**: camelCase (e.g., scheduleFCFS)
- **Variables**: camelCase (e.g., arrivalTime)
- **Constants**: UPPER_SNAKE_CASE (e.g., TIME_QUANTUM)
- **Packages**: lowercase (e.g., model, scheduler, gui)

## Code Style Guidelines

- **Indentation**: 4 spaces
- **Braces**: Opening on same line
- **Comments**: Javadoc for public methods
- **Line length**: Max 120 characters
- **Imports**: Organized by package

## Dependencies

### Java Standard Library
- **javax.swing**: GUI components
- **java.awt**: Graphics and layouts
- **java.util**: ArrayList, Comparator
- **java.io**: File operations

### No External Dependencies
- Pure Java implementation
- No third-party libraries required
- Runs on any JDK 8+ installation

## Version History

**Version 1.0** (Current)
- Complete implementation of 6 algorithms
- Multi-core simulation
- Full GUI with visualization
- Export functionality
- Comprehensive documentation

## Future Enhancements

### Planned Features
- [ ] Animated step-by-step execution
- [ ] PDF export with charts
- [ ] Save/load scenarios
- [ ] Multilevel queue scheduling
- [ ] Real-time visualization
- [ ] Network distributed scheduling

### Potential Improvements
- [ ] Unit test suite
- [ ] Performance profiling
- [ ] Internationalization (i18n)
- [ ] Dark mode theme
- [ ] Plugin architecture for algorithms

---

*This document provides complete structural documentation for the Job Scheduling Simulator project.*
