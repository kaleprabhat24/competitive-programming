# Make Array Odd Practice Problem in 1400 to 1600 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2027-01-01 |

---

## Problem Statement

### Make Array Odd

You are given an array AAA and an integer XXX. You are allowed to perform the following operation on the array:

- Select two **distinct** indices iii and jjj and set both AiA_iAi​ and AjA_jAj​ as ((Ai⊕Aj)∣X)((A_i \oplus A_j) \mid X)((Ai​⊕Aj​)∣X) simultaneously. Here ⊕\oplus⊕ and ∣\mid∣ denote the bitwise XOR and bitwise OR operations respectively.

Find the **minimum** number of operations required to make **all** elements of the array **odd**. If it is not possible to do so, print −1-1−1 instead.

### Input Format

- The first line of input will contain a single integer TTT, denoting the number of test cases.

- Each test case consists of two lines of input.

The first line of each test case contains two space-separated integers NNN, the size of the array and XXX.

- The next line contains NNN space-separated integers denoting the elements of the array AAA.

### Output Format

For each test case, output on a new line, the **minimum** number of operations required to make **all** elements of the array **odd**. If it is not possible to do so, print −1-1−1 instead.

### Constraints

- 1≤T≤1051 \leq T \leq 10^51≤T≤105

- 2≤N≤1052 \leq N \leq 10^52≤N≤105

- 0≤X<2300 \leq X \lt 2^{30}0≤X<230

- 0≤Ai<2300 \leq A_i \lt 2^{30}0≤Ai​<230

- The sum of NNN over all test cases won't exceed 10510^5105.

### Sample 1:

Input

Output

```
2
3 6
5 7 9
5 4
2 3 4 17 9

```

```
0
2
```

### Explanation:

**Test case 111:** All elements are already odd. Thus, the number of operation required will be 000.

**Test case 222:** We can make all elements odd using 222 operations -

- In first operation, we choose i=1,j=5i=1, j=5i=1,j=5.

Here, (Ai⊕Aj)∣X=(2⊕9)∣4=11∣4=15(A_i\oplus A_j)\mid X=(2 \oplus 9)\mid 4 = 11 \mid 4 = 15(Ai​⊕Aj​)∣X=(2⊕9)∣4=11∣4=15. Thus, the new array becomes [15,3,4,17,15][15,3,4,17,15][15,3,4,17,15].

- In second operation, we choose i=4,j=3i=4, j=3i=4,j=3.

Here, (Ai⊕Aj)∣X=(17⊕4)∣4=21∣4=21(A_i\oplus A_j)\mid X=(17 \oplus 4)\mid 4 = 21 \mid 4 = 21(Ai​⊕Aj​)∣X=(17⊕4)∣4=21∣4=21. Thus, the new array becomes [15,3,21,21,15][15,3,21, 21,15][15,3,21,21,15].

All elements of the array are odd now. It can be shown that we cannot achieve this in less than 222 operations.
