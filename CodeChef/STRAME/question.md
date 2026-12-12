# String Game Practice Problem in 1400 to 1600 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-12 |

---

## Problem Statement

### String Game 

Zlatan and Ramos are playing a game on a **binary** string SSS of length NNN.

Zlatan and Ramos make alternating moves with Zlatan going first.

In one move, a player will:

- Select an index iii (1≤i<N)(1 \leq i < N)(1≤i<N) such that Si≠Si+1S_i \neq S_{i+1}Si​=Si+1​ and delete both SiS_iSi​ and Si+1S_{i+1}Si+1​ from the string SSS. Note that NNN gets reduced by 222 when both characters are deleted. If a player cannot select any such index iii, he loses the game.

Determine the winner of the game if both players play optimally.

### Input Format

- The first line of input will contain a single integer TTT, denoting the number of test cases.

- Each test case consists of multiple lines of input.

The first line of each test case contains an integer NNN — the length of the binary string.

- The next line contains a binary string SSS of length NNN.

### Output Format

For each test case, if Zlatan will win the game, output `Zlatan`. Otherwise, output `Ramos`.

You can output each letter of the string in uppercase or lowercase. For example, `Ramos`, `ramos`, `RAMOS`, and `rAmOS` are all considered same.

### Constraints

- 1≤T≤1051 \leq T \leq 10^51≤T≤105

- 1≤N≤1051 \leq N \leq 10^51≤N≤105.

- SSS consists of 000 and 111 only.

- The sum of NNN over all test cases won't exceed 3⋅1053 \cdot 10^53⋅105.

### Sample 1:

Input

Output

```
5
1
0
2
11
2
10
3
111
3
101

```

```
Ramos
Ramos
Zlatan
Ramos
Zlatan

```

### Explanation:

**Test case 111:** Zlatan goes first and has no move to make. Thus, Ramos wins.

**Test case 222:** Zlatan goes first and has no move to make. Thus, Ramos wins.

**Test case 333:** Zlatan goes first and selects i=1i=1i=1 where S1≠S2S_1\neq S_2S1​=S2​. Thus, he removes S1S_1S1​ and S2S_2S2​.

Since the string is empty now, Ramos has no move to make and Zlatan wins.

**Test case 444:** Zlatan goes first and has no move to make. Thus, Ramos wins.

**Test case 555:** Zlatan goes first and selects i=1i=1i=1 where S1≠S2S_1\neq S_2S1​=S2​. Thus, he removes S1S_1S1​ and S2S_2S2​.

Since the string only has length 111 now, Ramos has no move to make and Zlatan wins.
