# Parallel Processing Practice Problem in 1400 to 1600 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-19 |

---

## Problem Statement

### Parallel Processing

There are NNN tasks waiting in line to be executed. The execution time for the ithi^{th}ith task is AiA_iAi​ seconds.

Chef has **two processors** to execute these NNN tasks. Both these processors work simultaneously. Each processor executes the assigned tasks one by one.

Chef assigns a **prefix** of these tasks to the first processor and the remaining tasks to the second processor.

For example, if there are 333 tasks, Chef can do one of the following:

- Assign no task to the first processor. This means, the second processor will execute tasks 1,21, 21,2 and 333.

- Assign task 111 to the first processor. This means, the second processor will execute tasks 222 and 333.

- Assign tasks 111 and 222 to the first processor. This means, the second processor will execute task 333.

- Assign tasks 1,21, 21,2 and 333 to the first processor. Thus, second processor would execute no tasks.

Find the **minimum** time in which all the tasks can be executed.

### Input Format

- First line will contain TTT, number of test cases. Then the test cases follow.

- The first line of each test case contains a single integer NNN, the number of tasks waiting to be executed.

- The second line of each test case contains NNN space separated positive integers A1,A2,…,ANA_1, A_2, \ldots, A_NA1​,A2​,…,AN​ denoting the execution time for each task.

### Output Format

For each test case, output in a single line, the minimum time in which all tasks can be executed.

### Constraints

- 1≤T≤1001 \leq T \leq 1001≤T≤100

- 1≤N≤1051 \leq N \leq 10^51≤N≤105

- 1≤Ai≤1051 \leq A_i \leq 10^51≤Ai​≤105

- The sum of NNN over all test cases is not more than 2⋅1052\cdot 10^52⋅105.

### Subtasks

**Subtask #1 (100 points):** original constraints

### Sample 1:

Input

Output

```
3
3
4 2 3
6
1 1 1 1 1 1
1
5
```

```
5
3
5
```

### Explanation:

**Test Case 1:** Chef assigns task 111 to the first processor and tasks 222 and 333 to the second processor. The first processor takes 444 seconds to execute task 111. The second processor takes 2+3=52+3 = 52+3=5 seconds to execute tasks 222 and 333. Thus, atleast 555 seconds are required to execute all tasks.

**Test Case 2:** Chef assigns tasks 1,21, 21,2 and 333 to the first processor. Processes 4,54, 54,5 ad 666 are executed by second processor.

**Test Case 3:** Chef assigns task 111 to the first processor. No task is executed by second processor.
