# Remove Element Practice Problem in 1400 to 1600 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-13 |

---

## Problem Statement

### Remove Element

You are given an array A=[A1,A2,…,AN]A = [A_1, A_2, \ldots, A_N]A=[A1​,A2​,…,AN​] consisting of NNN positive integers.

You are also given a constant KKK, using which you can perform the following operation on AAA:

- Choose two distinct indices iii and jjj such that Ai+Aj≤KA_i + A_j \le KAi​+Aj​≤K, and remove either AiA_iAi​ or AjA_jAj​ from AAA.

Is it possible to obtain an array consisting of only one element using several (possibly, zero) such operations?

### Input Format

- The first line of input contains a single integer TTT, denoting the number of test cases. The description of TTT test cases follows.

- The first line of each test case contains two space-separated integers NNN and KKK.

- The second line contains NNN space-separated integers A1,A2,…,ANA_1, A_2, \ldots, A_NA1​,A2​,…,AN​.

### Output Format

For each test case, print `"YES"` if it is possible to obtain an array consisting of only one element using the given operation, otherwise print `"NO"`.

You may print each character of the string in uppercase or lowercase (for example, the strings "yEs", "yes", "Yes" and "YES" will all be treated as identical).

### Constraints

- 1≤T≤1031 \leq T \leq 10^31≤T≤103

- 1≤N≤1051 \leq N \leq 10^51≤N≤105

- 1≤Ai,K≤1091 \leq A_i, K \leq 10^91≤Ai​,K≤109

- Sum of NNN over all test cases does not exceed 2⋅1052\cdot 10^52⋅105

### Sample 1:

Input

Output

```
3
1 3
1
3 3
2 2 2
4 7
1 4 3 5

```

```
YES
NO
YES

```

### Explanation:

**Test case 111:** The length of the array is already 111.

**Test case 222:** There is no way to delete an element from the given array.

**Test case 333:** One possible sequence of operations is:

- Choose i=1,j=4i = 1, j = 4i=1,j=4 and remove Aj=5A_j = 5Aj​=5. Hence the array becomes [1,4,3][1, 4, 3][1,4,3].

- Choose i=2,j=3i = 2, j = 3i=2,j=3 and remove Ai=4A_i = 4Ai​=4. Hence the array becomes [1,3][1, 3][1,3].

- Choose i=1,j=2i = 1, j = 2i=1,j=2 and remove Ai=1A_i = 1Ai​=1. Hence the array becomes [3][3][3], which is of length 111.
