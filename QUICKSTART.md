# Quick Start Guide

## 🚀 Getting Started in 3 Steps

### Step 1: Compile the Application

**Windows:**
```batch
compile.bat
```

**Linux/Mac:**
```bash
chmod +x compile.sh run.sh
./compile.sh
```

**Manual Compilation:**
```bash
cd JobSchedulingSimulator
mkdir bin
javac -d bin -cp bin src/model/*.java src/scheduler/*.java src/gui/*.java
```

### Step 2: Run the Application

**Windows:**
```batch
run.bat
```

**Linux/Mac:**
```bash
./run.sh
```

**Manual Execution:**
```bash
cd bin
java gui.MainWindow
```

### Step 3: Use the Simulator

1. **Click "Load Sample"** to load pre-configured tasks
2. **Select an algorithm** from the dropdown (e.g., "FCFS")
3. **Click "Run Simulation"** to see the results
4. **View the Gantt chart** and metrics

---

## 📋 Basic Usage

### Adding Tasks Manually

1. Enter task details:
   - **Task Name**: e.g., "P1", "Process1"
   - **Arrival Time**: When the task arrives (0-1000)
   - **Burst Time**: How long it takes to execute (1-100)
   - **Priority**: Task priority (1=highest, 10=lowest)

2. Click **"Add Task"**

3. Repeat for multiple tasks

### Running Simulations

#### Single Algorithm
1. Select algorithm from dropdown
2. Configure parameters if needed:
   - **Round Robin**: Set time quantum (1-10)
   - **Priority with Aging**: Set aging threshold (1-10)
3. Click **"Run Simulation"**

#### Compare All Algorithms
1. Add your tasks
2. Click **"Compare All Algorithms"**
3. Switch to **"Comparison"** tab to see results

### Understanding Results

#### Gantt Chart
- **Colored blocks**: Each task's execution
- **Timeline**: Shows time progression
- **Task labels**: Identify which task is running

#### Metrics Tab
- **Task Table**: Individual task statistics
- **Summary**: Average performance metrics

#### Comparison Tab
- **Side-by-side**: All algorithms compared
- **Best values**: Easy identification of optimal algorithm

---

## 🎯 Sample Scenarios

### Scenario 1: Basic FCFS
```
Tasks:
- P1: Arrival=0, Burst=8, Priority=3
- P2: Arrival=1, Burst=4, Priority=1
- P3: Arrival=2, Burst=2, Priority=2

Algorithm: FCFS
Result: P1 → P2 → P3
```

### Scenario 2: Priority Scheduling
```
Same tasks as above
Algorithm: Priority Scheduling
Result: P1 → P2 → P3 (P2 has highest priority but arrives after P1 starts)
```

### Scenario 3: Round Robin
```
Same tasks as above
Algorithm: Round Robin (TQ=2)
Result: P1(2) → P2(2) → P3(2) → P1(2) → P2(2) → P1(2) → P1(2)
```

---

## 🔧 Advanced Features

### Multi-Core Simulation
1. Go to **Advanced → Multi-Core Simulator**
2. Set number of cores (1-8)
3. Select multi-core algorithm
4. Run simulation

### Export Results
1. Run a simulation
2. Go to **File → Export Results**
3. Choose save location
4. Results saved as text file

### Keyboard Shortcuts
- **Ctrl+R**: Run simulation (when focused)
- **Ctrl+E**: Export results
- **Ctrl+Q**: Quit application

---

## 📊 Understanding Metrics

### Waiting Time (WT)
Time spent waiting in the ready queue
- **Lower is better**
- Formula: `WT = TAT - BT`

### Turnaround Time (TAT)
Total time from arrival to completion
- **Lower is better**
- Formula: `TAT = CT - AT`

### Response Time (RT)
Time from arrival to first execution
- **Lower is better**
- Formula: `RT = First Start - AT`

### CPU Utilization
Percentage of time CPU is busy
- **Higher is better**
- Formula: `(Total Burst / Total Time) × 100`

### Throughput
Tasks completed per time unit
- **Higher is better**
- Formula: `Tasks / Total Time`

### Context Switches
Number of task switches
- **Lower is better** (less overhead)
- Varies by algorithm

---

## 🎓 Learning Tips

### Understanding Algorithms

1. **Start with FCFS**: Simplest algorithm
2. **Try SJF**: See how burst time affects waiting
3. **Compare Priority**: Observe starvation potential
4. **Experiment with RR**: Adjust time quantum
5. **Test SRTF**: See preemption in action
6. **Use Aging**: Prevent starvation

### Best Practices

- **Use sample tasks** first to understand behavior
- **Compare all algorithms** on same task set
- **Vary parameters** (time quantum, aging threshold)
- **Try edge cases** (all same arrival, all same burst)
- **Export results** for analysis

### Common Patterns

**Convoy Effect (FCFS)**
- Long task arrives first
- Short tasks wait unnecessarily
- Solution: Use SJF or SRTF

**Starvation (SJF/Priority)**
- Low priority tasks never execute
- Short tasks keep arriving
- Solution: Use aging

**Context Switch Overhead (RR/SRTF)**
- Too many switches
- Performance degradation
- Solution: Adjust time quantum

---

## 🐛 Troubleshooting

### Application Won't Start
**Problem**: Java not found
**Solution**: Install JDK 8+ and add to PATH

### Compilation Errors
**Problem**: javac not recognized
**Solution**: Install JDK, not just JRE

### No Gantt Chart
**Problem**: Simulation not run
**Solution**: Add tasks and click "Run Simulation"

### Metrics Show Zero
**Problem**: Invalid task data
**Solution**: Ensure burst time > 0

---

## 💡 Tips & Tricks

### Efficient Testing
1. Load sample tasks
2. Compare all algorithms
3. Analyze comparison table
4. Export for documentation

### Custom Scenarios
1. Create realistic workloads
2. Mix short and long tasks
3. Vary arrival times
4. Test different priorities

### Performance Analysis
1. Note average waiting time
2. Compare CPU utilization
3. Count context switches
4. Identify best algorithm for scenario

---

## 📚 Next Steps

1. **Read README.md**: Complete documentation
2. **Study ALGORITHMS.md**: Detailed algorithm explanations
3. **Review PROJECT_STRUCTURE.md**: Code organization
4. **Experiment**: Try different scenarios
5. **Extend**: Add your own algorithms

---

## 🎉 Example Session

```
1. Launch application
2. Click "Load Sample" → 5 tasks loaded
3. Select "FCFS" → Click "Run Simulation"
   Result: Avg WT = 5.40, CPU = 96.67%
4. Select "SJF" → Click "Run Simulation"
   Result: Avg WT = 4.20, CPU = 96.67%
5. Click "Compare All Algorithms"
6. Switch to "Comparison" tab
7. Observe: SJF has lowest avg WT
8. File → Export Results → Save
```

---

## 🆘 Need Help?

- **Documentation**: See README.md
- **Algorithms**: See ALGORITHMS.md
- **Structure**: See PROJECT_STRUCTURE.md
- **Issues**: Check troubleshooting section

---

**Enjoy exploring CPU scheduling algorithms! 🚀**

*Version 1.0 - Complete Interactive Simulator*
