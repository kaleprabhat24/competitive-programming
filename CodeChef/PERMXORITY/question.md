# Permutation Xority Practice Problem in 1400 to 1600 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-26 |

---

## Problem Statement

### Permutation Xority

You are given an integer NNN. Construct a permutation AAA of length NNN which is **attractive**.

A permutation is called **attractive** if the bitwise XOR of all absolute differences of adjacent pairs of elements is equal to 000.

Formally, a permutation A=[A1,A2,…,AN]A = [A_1, A_2, \ldots, A_N]A=[A1​,A2​,…,AN​] of length NNN is said to be attractive if:

∣A1−A2∣⊕∣A2−A3∣⊕…⊕∣AN−1−AN∣=0|A_{1}-A_{2}|  \oplus |A_{2}-A_{3}| \oplus \ldots \oplus |A_{N-1} - A_{N}| = 0∣A1​−A2​∣⊕∣A2​−A3​∣⊕…⊕∣AN−1​−AN​∣=0

where ⊕\oplus⊕ denotes the bitwise XOR operation.

Output **any** attractive permutation of length NNN. If no attractive permutation exists, print −1-1−1 instead.

**Note:** A permutation of length NNN is an array A=[A1,A2,…,AN]A = [A_1, A_2, \ldots, A_N]A=[A1​,A2​,…,AN​] such that every integer from 111 to NNN occurs exactly once in AAA. For example, [1,2,3][1, 2, 3][1,2,3] and [2,3,1][2, 3, 1][2,3,1] are permutations of length 333, but [1,2,1][1, 2, 1][1,2,1], [4,1,2][4, 1, 2][4,1,2], and [2,3,1,4][2, 3, 1, 4][2,3,1,4] are not.

### Input Format

- The first line of input contains a single integer TTT, denoting the number of test cases. The description of TTT test cases follows.

- Each test case consists of a single line of input, containing one integer NNN.

### Output Format

For each test case, output on a single line an attractive permutation of NNN integers, or −1-1−1 if no attractive permutation exists.

### Constraints

- 1≤T≤10001 \leq T \leq 10001≤T≤1000

- 2≤N≤1052 \leq N \leq 10^52≤N≤105

- Sum of NNN over all cases won't exceed 2⋅1052 \cdot 10^52⋅105.

### Sample 1:

Input

Output

```
2
3
6
```

```
3 2 1
5 2 3 6 4 1 

```

### Explanation:

**Test Case 111:** ∣3−2∣⊕∣2−1∣=1⊕1=0 |3-2| \oplus |2-1|  =  1 \oplus 1 = 0∣3−2∣⊕∣2−1∣=1⊕1=0

Note that there are other correct answers — for example, [1,2,3][1, 2, 3][1,2,3] would also be accepted as correct.

**Test Case 222:** ∣5−2∣⊕∣2−3∣⊕∣3−6∣⊕∣6−4∣⊕∣4−1∣=3⊕1⊕3⊕2⊕3=0 |5-2| \oplus |2-3| \oplus |3-6| \oplus |6-4| \oplus |4-1| = 3 \oplus 1 \oplus 3 \oplus 2 \oplus 3 = 0∣5−2∣⊕∣2−3∣⊕∣3−6∣⊕∣6−4∣⊕∣4−1∣=3⊕1⊕3⊕2⊕3=0
