# Trace of Matrix Practice Problem in 1000 to 1400 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-05 |

---

## Problem Statement

### Trace of Matrix

Chef is learning linear algebra. Recently, he learnt that for a square matrix MMM, trace(M)\mathop{\rm trace}(M)trace(M) is defined as the sum of all elements on the main diagonal of MMM (an element lies on the main diagonal if its row index and column index are equal).

Now, Chef wants to solve some excercises related to this new quantity, so he wrote down a square matrix AAA with size N×NN\times NN×N. A square *submatrix* of AAA with size l×ll\times ll×l is a contiguous block of l×ll\times ll×l elements of AAA. Formally, if BBB is a submatrix of AAA with size l×ll\times ll×l, then there must be integers rrr and ccc (1≤r,c≤N+1−l1\le r, c \le N+1-l1≤r,c≤N+1−l) such that Bi,j=Ar+i−1,c+j−1B_{i,j} = A_{r+i-1, c+j-1}Bi,j​=Ar+i−1,c+j−1​ for each 1≤i,j≤l1 \le i, j \le l1≤i,j≤l.

Help Chef find the maximum trace of a square submatrix of AAA.

### Input

- The first line of the input contains a single integer TTT denoting the number of test cases. The description of TTT test cases follows.

- The first line of each test case contains a single integer NNN.

- NNN lines follow. For each iii (1≤i≤N1 \le i \le N1≤i≤N), the iii-th of these lines contains NNN space-separated integers Ai,1,Ai,2,…,Ai,NA_{i,1}, A_{i,2}, \dots, A_{i, N}Ai,1​,Ai,2​,…,Ai,N​ denoting the iii-th row of the matrix AAA.

### Output

For each test case, print a single line containing one integer — the maximum possible trace.

### Constraints

- 1≤T≤1001 \le T \le 1001≤T≤100

- 2≤N≤1002 \le N \le 1002≤N≤100

- 1≤Ai,j≤1001 \le A_{i,j} \le 1001≤Ai,j​≤100 for each valid i,ji, ji,j

### Subtasks

**Subtask #1 (100 points):** original constraints

### Sample 1:

Input

Output

```
1
3
1 2 5
6 3 4
2 7 1
```

```
13
```

### Explanation:

**Example case 1:** The submatrix with the largest trace is

```
6 3
2 7

```

which has trace equal to 6+7=136 + 7 = 136+7=13. (This submatrix is obtained for r=2,c=1,l=2r=2, c=1, l=2r=2,c=1,l=2.)
