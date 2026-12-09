# Array Halves Practice Problem in 1400 to 1600 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-09 |

---

## Problem Statement

### Array Halves

Chef has a permutation PPP of length 2⋅N2 \cdot N2⋅N. He can perform the following operation on PPP:

- Select an index iii (1≤i<2⋅N)(1 \le i \lt 2 \cdot N)(1≤i<2⋅N) and swap PiP_iPi​ and Pi+1P_{i + 1}Pi+1​.

Chef would call the permutation PPP *good*, if the **maximum** element of the first half of PPP is **less** than the **minimum** element of the second half of PPP.

Formally max⁡(1≤i≤N)Pi<min⁡(N<i≤2⋅N)Pi\displaystyle \max_{(1 \le i \le N)} P_i \lt \min_{(N \lt i \le 2 \cdot N)} P_i(1≤i≤N)max​Pi​<(N<i≤2⋅N)min​Pi​.

Find the **minimum** number of operations Chef needs to apply to make PPP *good*.

**Note:** A permutation of length NNN is an array where every integer from 111 to NNN occurs exactly once.

### Input Format

- The first line contains a single integer TTT — the number of test cases. Then the test cases follow.

- The first line of each test case contains an integer NNN — half the size of the permutation PPP.

- The second line of each test case contains 2⋅N2 \cdot N2⋅N space-separated integers P1,P2,…,P2⋅NP_1, P_2, \dots, P_{2 \cdot N}P1​,P2​,…,P2⋅N​ denoting the permutation PPP.

### Output Format

For each test case, output the minimum number of operations required to make PPP *good*.

### Constraints

- 1≤T≤1051 \leq T \leq 10^51≤T≤105

- 1≤N≤1051 \leq N \leq 10^51≤N≤105

- PPP is a permutation of length 2⋅N2 \cdot N2⋅N

- The sum of NNN over all test cases won't exceed 2⋅1052 \cdot 10^52⋅105.

### Sample 1:

Input

Output

```
3
2
3 2 1 4
3
1 2 3 4 5 6
3
6 5 4 3 2 1

```

```
2
0
9

```

### Explanation:

**Test case 111:** We can perform the following operations:

- Apply operation at i=1i = 1i=1: [3,2,1,4]→[2,3,1,4][3, 2, 1, 4] \rightarrow [2, 3, 1, 4][3,2,1,4]→[2,3,1,4]

- Apply operation at i=2i = 2i=2: [2,3,1,4]→[2,1,3,4][2, 3, 1, 4] \rightarrow [2, 1, 3, 4][2,3,1,4]→[2,1,3,4]

**Test case 222:** PPP is already good.
