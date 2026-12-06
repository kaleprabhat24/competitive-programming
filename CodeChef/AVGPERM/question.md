# Average Permutation Practice Problem in 1400 to 1600 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-06 |

---

## Problem Statement

### Average Permutation

You are given an integer NNN.

Find a permutation P=[P1,P2,…,PN]P = [P_1, P_2, \ldots, P_N]P=[P1​,P2​,…,PN​] of the integers {1,2,…,N}\{1, 2, \ldots, N\}{1,2,…,N} such that sum of averages of all consecutive triplets is minimized, i.e.

∑i=1N−2Pi+Pi+1+Pi+23\sum_{i=1}^{N-2} \frac{P_i + P_{i+1} + P_{i+2}}{3}i=1∑N−2​3Pi​+Pi+1​+Pi+2​​

is minimized.

If multiple permutations are possible, print any of them.

### Input Format

- The first line of input will contain a single integer TTT, denoting the number of test cases.

- The first and only line of each test case contains an integer N, the size of the permutation.

### Output Format

For each test case, output on a new line a permutation which satisfies the above conditions.

### Constraints

- 1≤T≤10001 \leq T \leq 10001≤T≤1000

- 3≤N≤1053 \leq N \leq 10^53≤N≤105

- The sum of NNN over all test cases won't exceed 3⋅1053\cdot 10^53⋅105.

### Sample 1:

Input

Output

```
2
4
3

```

```
3 2 1 4
3 2 1
```

### Explanation:

**Test case 111:** The sum is P1+P2+P33+P2+P3+P43=3+2+13+2+1+43=6/3+7/3=4.333…\frac{P_1 + P_2 + P_3}{3} + \frac{P_2 + P_3 + P_4}{3} = \frac{3 + 2 + 1}{3} + \frac{2 + 1 + 4}{3} = 6/3 + 7/3 = 4.333\ldots3P1​+P2​+P3​​+3P2​+P3​+P4​​=33+2+1​+32+1+4​=6/3+7/3=4.333… Among all possible permutations of {1,2,3,4}\{1, 2, 3, 4\}{1,2,3,4}, this is one of the permutations which provides the minimum result.

**Test case 222:** The sum is 3+2+13=6/3=2\frac{3+2+1}{3} = 6/3 = 233+2+1​=6/3=2. Every permutation of size 333 will have this value, hence it is the minimum possible.
