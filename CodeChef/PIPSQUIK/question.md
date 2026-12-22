# Full Barrier Alchemist Practice Problem in 1400 to 1600 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-22 |

---

## Problem Statement

### Full Barrier Alchemist

Edward Elric is chasing after Scar. To stop Edward, Scar creates NNN barriers in the way, numbered from 111 to NNN.
Each barrier Scar created is either one of the following two types.

- Type 1 barrier - This barrier starts from a height XXX above the ground and extends till the sky.

- Type 2 barrier - This barrier starts from the ground and extends up to height XXX above the ground.

The height of Edward is HHH units and he has an alchemic life force of LLL units. Moreover, he can duck by Y1Y_{1}Y1​ units and jump by height Y2Y_{2}Y2​ units (as explained in the figures). He starts crossing barriers in sequence, starting from barrier 111 till the barrier NNN. Whenever he can't pass a barrier by ducking or jumping (considered passed even when the barrier just touches him), he uses Alchemy to break the barrier. However, this costs him a single unit of his alchemic life force.

If after breaking a barrier no life force is left, Edward gets completely exhausted, unable to pass that barrier.

How many barriers can Edward cross?

And remember never to call him a pipsqueak if his height is too short!

### Input:

- The first line contains TTT, the number of test cases. Then the test cases follow.

- For each test case, the first line contains five integers NNN, HHH, Y1Y_{1}Y1​, Y2Y_{2}Y2​ and LLL.

- The i-th of the next NNN lines contains two integers tit_{i}ti​ and XiX_{i}Xi​ for the ithi^{th}ith barrier where ti=1t_{i} = 1ti​=1 denotes a Type 1 Barrier and ti=2t_{i} = 2ti​=2 denotes a Type 2 barrier.

### Output:

For each test case print a single line containing the number of barriers Edward can pass.

### Constraints

- 1≤T≤1001 \leq T\leq 1001≤T≤100

- 1≤N≤1031 \leq N\leq 10^{3}1≤N≤103

- 2≤H≤1032 \leq H\leq 10^{3}2≤H≤103

- 1≤Y1<H1 \leq Y_{1} < H1≤Y1​<H

- 1≤Y2≤1031 \leq Y_{2} \leq 10^{3}1≤Y2​≤103

- 1≤L≤N1 \leq L \leq N1≤L≤N

- 1≤ti≤21 \leq t_{i} \leq 21≤ti​≤2

- 1≤Xi≤1031 \leq X_{i}\leq 10^{3}1≤Xi​≤103

### Sample 1:

Input

Output

```
3
6 5 1 2 3
2 2
2 1
1 10
2 8
2 4
1 2
1 4 2 5 1
2 6
6 5 1 2 3
2 2
2 1
1 10
2 8
2 4
1 6
```

```
5
0
6
```

### Explanation:

**Test Case 1:**

Given N=6N = 6N=6, H=5H = 5H=5, Y1=1Y_{1} = 1Y1​=1, Y2=2Y_{2} = 2Y2​=2 and L=3L = 3L=3.

He passes the first three barriers by either ducking or jumping. He uses alchemic life force for breaking 4th4^{th}4th, 5th5^{th}5th and 6th6^{th}6th barriers because he cannot pass them by either jumping or ducking. He gets exhausted after breaking the 6th6^{th}6th barrier and is unable to pass it. So, in total he passes 555 barriers.
