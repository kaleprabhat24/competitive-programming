# Plusle and Minun on Array Practice Problem in 1400 to 1600 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-11 |

---

## Problem Statement

### Plusle and Minun on Array

Chef has an array AAA of length NNN. He defines the *alternating sum* of the array as:

- S=∣A1∣−∣A2∣+∣A3∣−∣A4∣+…(−1)N−1⋅∣AN∣S = |A_1| - |A_2| + |A_3| - |A_4| + \ldots (-1)^{N-1}\cdot |A_N|S=∣A1​∣−∣A2​∣+∣A3​∣−∣A4​∣+…(−1)N−1⋅∣AN​∣

Chef is allowed to perform the following operation on the array **at most once**:

- Choose two indices iii and jjj (1≤i<j≤N)(1 \leq i <  j \leq N)(1≤i<j≤N) and swap the elements AiA_iAi​ and AjA_jAj​.

Find the **maximum** *alternating sum* Chef can achieve by performing the operation **at most once**.

**Note:** ∣X∣|X|∣X∣ denotes the absolute value of XXX. For example, ∣−4∣=4|-4| = 4∣−4∣=4 and ∣7∣=7|7| = 7∣7∣=7.

### Input Format

- The first line will contain TTT - the number of test cases. Then the test cases follow.

- First line of each test case contains a single integer NNN - size of the array AAA.

- Second line of each test case contains NNN space separated integers - denoting the elements of array AAA.

### Output Format

For each testcase, output in a single line, the **maximum** *alternating sum* Chef can obtain by performing the operation **at most once**.

### Constraints

- 1≤T≤1051 \leq T \leq 10^51≤T≤105

- 2≤N≤1052 \leq N \leq 10^52≤N≤105

- −109≤Ai≤109-10^9 \leq A_i \leq 10^9−109≤Ai​≤109

- Sum of NNN over all test cases does not exceed 2⋅1052 \cdot 10^52⋅105.

### Sample 1:

Input

Output

```
2
2
10 -10
7
-3 -2 -1 0 1 2 3

```

```
0
6

```

### Explanation:

**Test Case 111:** One optimal way is to perform no operations. Thus the alternating sum is ∣10∣−∣−10∣=10−10=0|10| - |-10| = 10 - 10 = 0∣10∣−∣−10∣=10−10=0.

**Test Case 222:** One optimal way is to choose i=2i = 2i=2 and j=5j = 5j=5. After swapping, the array is [−3,1,−1,0,−2,2,3][-3, 1, -1, 0, -2, 2, 3][−3,1,−1,0,−2,2,3]. The alternating sum in this case is ∣−3∣−∣1∣+∣−1∣−∣0∣+∣−2∣−∣2∣+∣3∣=6|-3| - |1| + |-1| - |0| + |-2| - |2| + |3| = 6∣−3∣−∣1∣+∣−1∣−∣0∣+∣−2∣−∣2∣+∣3∣=6.
