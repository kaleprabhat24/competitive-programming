# Convert to permutation Practice Problem in 1000 to 1400 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-03 |

---

## Problem Statement

### Convert to permutation

You are given an array AAA of size NNN. In one operation, you can:

- Choose an index iii (1≤i≤N)(1\le i \le N)(1≤i≤N) and increase AiA_iAi​ by 111.

Find the **minimum** number of operations required to convert the array AAA into a *permutation* of size NNN. If it is impossible to do so, print −1-1−1.

Note that a *permutation* of size NNN contains each element from 111 to NNN exactly once.

### Input Format

- The first line of input will contain a single integer TTT, denoting the number of test cases.

- Each test case consists of multiple lines of input.

The first line of each test case contains the integer NNN — the size of the array.

- The next line contains NNN space-separated integers, the elements of the array AAA.

### Output Format

For each test case, output on a new line, the **minimum** number of operations required to convert the array AAA into a *permutation* of size NNN.

If it is impossible to do so, print −1-1−1.

### Constraints

- 1≤T≤5001 \leq T \leq 5001≤T≤500

- 1≤N≤10001 \leq N \leq 10001≤N≤1000

- 0≤Ai≤10000 \leq A_i \leq 10000≤Ai​≤1000

### Sample 1:

Input

Output

```
4
4
3 1 1 2
3
0 3 3
3
3 2 1
3
2 0 1

```

```
3
-1
0
3
```

### Explanation:

**Test case 111:** We can convert the array AAA into a permutation using 333 operations:

- Operation 111: Choose i=3i = 3i=3 and increase AiA_iAi​ by 111. Thus, the array becomes A=[3,1,2,2]A = [3, 1, 2, 2]A=[3,1,2,2].

- Operation 222: Choose i=3i = 3i=3 and increase AiA_iAi​ by 111. Thus, the array becomes A=[3,1,3,2]A = [3, 1, 3, 2]A=[3,1,3,2].

- Operation 333: Choose i=3i = 3i=3 and increase AiA_iAi​ by 111. Thus, the array becomes A=[3,1,4,2]A = [3, 1, 4, 2]A=[3,1,4,2].

It can be shown that this is the minimum number of operations required to convert AAA into a permutation.

**Test case 222:** The given array cannot be converted into a permutation using any number of operations.

**Test case 333:** The given array is already a permutation. Thus, we require 000 operations.

**Test case 444:** We can convert the array AAA into a permutation using 333 operations:

- Operation 111: Choose i=1i = 1i=1 and increase AiA_iAi​ by 111. Thus, the array becomes A=[3,0,1]A = [3, 0, 1]A=[3,0,1].

- Operation 222: Choose i=2i = 2i=2 and increase AiA_iAi​ by 111. Thus, the array becomes A=[3,1,1]A = [3, 1, 1]A=[3,1,1].

- Operation 333: Choose i=3i = 3i=3 and increase AiA_iAi​ by 111. Thus, the array becomes A=[3,1,2]A = [3, 1, 2]A=[3,1,2].

It can be shown that this is the minimum number of operations required to convert AAA into a permutation.
