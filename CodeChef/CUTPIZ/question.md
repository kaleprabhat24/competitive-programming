# Cutting Pizza Practice Problem in 1400 to 1600 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2027-01-02 |

---

## Problem Statement

### Cutting Pizza

Vasya has ordered a pizza delivery. The pizza can be considered a perfect circle. There were nnn premade cuts in the pizza when it was delivered. Each cut is a straight segment connecting the center of the pizza with its boundary.

Let OOO be the center of the pizza, PiP_iPi​ be the endpoint of the iii-th cut lying on the boundary, and RRR be the point of the boundary straight to the right of OOO. Then the counterclockwise-measured angle ∠ROPi\angle ROP_i∠ROPi​ is equal to aia_iai​ degrees, where aia_iai​ is an integer between 000 and 359359359. Note that angles between 000 and 180180180 angles correspond to PiP_iPi​ in the top half of the pizza, while angles between 180180180 and 360360360 angles correspond to the bottom half.

Vasya may cut his pizza a few more times, and the new cuts still have to be straight segments starting at the center. He wants to make the pizza separated into several equal slices, with each slice being a circular sector with no cuts inside of it. How many new cuts Vasya will have to make?

### Input:

The first line of input contains TTT , i.e number of test cases per file.

The first line of each test case contains a single integer n−n-n−  the numbers of premade cuts (2≤n≤3602 \leq n \leq 3602≤n≤360).

The second lines contains nnn integers a1,…,an−a_1, \ldots, a_n-a1​,…,an​− angles of the cuts 1,…,n1, \ldots, n1,…,n respectively (0≤a1<…,an−1<3600 \leq a_1 < \ldots, a_{n - 1} < 3600≤a1​<…,an−1​<360).

### Output:

Print a single integer−-− the smallest number of additional cuts Vasya has to make so that the pizza is divided into several equal slices.

### Constraints

- 1≤T≤361  \leq T  \leq 361≤T≤36

- 2≤n≤3602 \leq n \leq 3602≤n≤360

- 0≤a1<…,an−1<3600 \leq a_1 < \ldots, a_{n - 1} < 3600≤a1​<…,an−1​<360

### Sample 1:

Input

Output

```
3
4 
0 90 180 270
2
90 210
2
0 1
```

```
0
1
358
```

### Explanation:

In the first sample the pizza is already cut into four equal slices.

In the second sample the pizza will be cut into three equal slices after making one extra cut at 330330330 degrees.

In the third sample Vasya will have to cut his pizza into 360360360 pieces of 111 degree angle each.
