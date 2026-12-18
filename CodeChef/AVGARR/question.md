# Average Array Practice Problem in 1400 to 1600 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-18 |

---

## Problem Statement

### Average Array

You are given two integers NNN and XXX. Output an array AAA of length NNN such that:

- −1000≤Ai≤1000-1000 \le A_i \le 1000−1000≤Ai​≤1000 for all 1≤i≤N1 \le i \le N1≤i≤N.

- All AiA_iAi​ are **distinct**.

- mean(A)=X\texttt{mean}(A) = Xmean(A)=X.

If there are multiple answers, print any. It is guaranteed that under the given constraints at least one array satisfying the given conditions exists.

As a reminder, the mean of an array BBB of size MMM is defined as: mean(B)=∑i=1MBiM\texttt{mean}(B) = \dfrac{\sum_{i = 1}^{M} B_i}{M}mean(B)=M∑i=1M​Bi​​.

For example, mean([3,1,4,8])=3+1+4+84=164=4\texttt{mean}([3, 1, 4, 8]) = \frac{3 + 1 + 4 + 8}{4} = \frac{16}{4} = 4mean([3,1,4,8])=43+1+4+8​=416​=4.

### Input Format

- The first line contains a single integer TTT - the number of test cases. Then the test cases follow.

- The first and only line of each test case contains two integers NNN and XXX - the size of the array AAA and the mean of the array AAA.

### Output Format

For each test case, output an array AAA of length NNN which satisfies the given conditions.

### Constraints

- 1≤T≤1001 \leq T \leq 1001≤T≤100

- 1≤N≤10001 \le N \le 10001≤N≤1000

- 0≤X≤1000 \le X \le 1000≤X≤100

### Sample 1:

Input

Output

```
3
3 7
5 1
1 10

```

```
5 10 6
1 2 3 4 -5
10

```

### Explanation:

**Test case 1:** mean([5,10,6])=5+10+63=213=7\texttt{mean}([5, 10, 6]) = \frac{5 + 10 + 6}{3} = \frac{21}{3} = 7mean([5,10,6])=35+10+6​=321​=7.

**Test case 2:** mean([1,2,3,4,−5])=1+2+3+4+(−5)5=55=1\texttt{mean}([1, 2, 3, 4, -5]) = \frac{1 + 2 + 3 + 4 + (-5)}{5} = \frac{5}{5} = 1mean([1,2,3,4,−5])=51+2+3+4+(−5)​=55​=1.

**Test case 3:** mean([10])=101=10\texttt{mean}([10]) = \frac{10}{1} = 10mean([10])=110​=10.
