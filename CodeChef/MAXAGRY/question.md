# Maximum Angriness Practice Problem in 1400 to 1600 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-25 |

---

## Problem Statement

### Maximum Angriness

Alice and Bob were playing a game yet again but this time, Bob already lost the game. Now he wants to take revenge.

Bob saw a jigsaw puzzle which was solved by Alice and decided to jumble the puzzle pieces again. There are NNN puzzle pieces in a line numbered from 111 to NNN in increasing order and he has KKK minutes before Alice catches him.

Bob can **swap any two pieces** of the puzzle. Each swap takes 111 minute, and so Bob can make **at most** KKK swaps.

Let AiA_iAi​ denote the piece in the iii-th position after Bob finishes making his swaps.

Alice's *angriness* is defined to be the number of pairs (i,j)(i, j)(i,j) such that 1≤i<j≤N1 \leq i \lt j \leq N1≤i<j≤N and Ai>AjA_i \gt A_jAi​>Aj​.

Bob would like to make Alice as angry as possible, so he asks for your help: if he performs his swaps optimally, what is the **maximum *angriness*** he can achieve?

### Input Format

- The first line of input contains an integer TTT, denoting the number of test cases.

- The first and only line of each test case contains two space-separated integers NNN and KKK: the number of pieces and the number of swaps Bob can make.

### Output Format

- For each test case, output on a new line a single integer: Alice's maximum possible angriness.

### Constraints

- 1≤T≤1051 \leq T \leq 10^51≤T≤105

- 1≤N≤1091 \leq N \leq 10^{9}1≤N≤109

- 1≤K≤1091 \leq K \leq 10^{9}1≤K≤109

### Sample 1:

Input

Output

```
4
7 3
1 4
8 2
5 3

```

```
21
0
22
10

```

### Explanation:

**Test case 111:** N=7N = 7N=7, so the pieces are initially arranged as [1,2,3,4,5,6,7][1, 2, 3, 4, 5, 6, 7][1,2,3,4,5,6,7]. Bob can make K=3K = 3K=3 swaps. One optimal way of swapping is as follows:

- First, swap 222 and 666. Now the pieces are [1,6,3,4,5,2,7][1, 6, 3, 4, 5, 2, 7][1,6,3,4,5,2,7]

- Next, swap 111 and 777. Now the pieces are [7,6,3,4,5,2,1][7, 6, 3, 4, 5, 2, 1][7,6,3,4,5,2,1]

- Finally, swap 333 and 555. Now the pieces are [7,6,5,4,3,2,1][7, 6, 5, 4, 3, 2, 1][7,6,5,4,3,2,1]

The angriness of this sequence is 212121, which is the maximum possible.

**Test case 222:** N=1N = 1N=1, so no swaps can be made. The answer is always 000.
