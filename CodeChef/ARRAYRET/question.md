# Retrieve the Array Practice Problem in 1000 to 1400 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-02 |

---

## Problem Statement

### Retrieve the Array

Chef has an array AAA of length NNN.

Let f(i)f(i)f(i) denote the sum A1+A2+⋯+Ai A_1 + A_2 + \dots + A_i \,A1​+A2​+⋯+Ai​ and let g(i)g(i)g(i) denote the sum Ai+Ai+1+⋯+ANA_i + A_{i + 1} + \dots + A_NAi​+Ai+1​+⋯+AN​.

Chef creates another array BBB of length NNN such that Bi=f(i)+g(i)B_i = f(i) + g(i)Bi​=f(i)+g(i) for all 1≤i≤N1 \leq i \leq N1≤i≤N.

Now, Chef has lost the original array AAA and needs your help to recover it, given array BBB. It is guaranteed that Chef has obtained the array BBB from a valid array AAA.

### Input Format

- The first line contains a single integer TTT — the number of test cases. Then the test cases follow.

- The first line of each test case contains an integer NNN — the size of the array AAA.

- The second line of each test case contains NNN space-separated integers B1,B2,…,BNB_1, B_2, \dots, B_NB1​,B2​,…,BN​ denoting the array BBB.

### Output Format

For each testcase, output NNN space separated integers A1,A2,…,ANA_1, A_2, \dots, A_NA1​,A2​,…,AN​ denoting the array AAA.

Note that 1≤Ai≤1051 \leq A_i \leq 10^51≤Ai​≤105 must hold for all 1≤i≤N1 \leq i \leq N1≤i≤N and it is guaranteed that a valid array AAA that meets these constraints exists.

If there are multiple answers, output any.

### Constraints

- 1≤T≤10001 \leq T \leq 10001≤T≤1000

- 1≤N≤1051 \leq N \leq 10^51≤N≤105

- 1≤Bi≤2⋅10101 \leq B_i \leq 2 \cdot 10^{10}1≤Bi​≤2⋅1010

- Th sum of NNN over all test cases does not exceed 10510^5105.

- 1≤Ai≤1051 \leq A_i \leq 10^51≤Ai​≤105

- It is guaranteed that a valid array AAA always exists.

### Sample 1:

Input

Output

```
4
1
6
3
7 8 9
4
13 15 13 14
2
25 20

```

```
3 
1 2 3 
2 4 2 3 
10 5 

```

### Explanation:

**Test case 1:** For A=[3]A = [3]A=[3], B=[6]B = [6]B=[6]. B1=f(1)+g(1)=3+3=6B_1 = f(1) + g(1) = 3 + 3 = 6B1​=f(1)+g(1)=3+3=6.

**Test case 2:** For A=[1,2,3]A = [1, 2, 3]A=[1,2,3], B=[7,8,9]B = [7, 8, 9]B=[7,8,9].

- B1=f(1)+g(1)=1‾+1+2+3‾=7B_1 = f(1) + g(1) = \underline{1} + \underline{1 + 2 + 3} = 7B1​=f(1)+g(1)=1​+1+2+3​=7

- B2=f(2)+g(2)=1+2‾+2+3‾=8B_2 = f(2) + g(2) = \underline{1 + 2} + \underline{2 + 3} = 8B2​=f(2)+g(2)=1+2​+2+3​=8

- B3=f(3)+g(3)=1+2+3‾+3‾=9B_3 = f(3) + g(3) = \underline{1 + 2 + 3} + \underline{3} = 9B3​=f(3)+g(3)=1+2+3​+3​=9
