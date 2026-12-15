# Fit to Play Practice Problem in 1400 to 1600 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-15 |

---

## Problem Statement

### Fit to Play

Rayne Wooney has been one of the top players for his football club for the last few years. But unfortunately, he got injured during a game a few months back and has been out of play ever since.

He's got proper treatment and is eager to go out and play for his team again. Before doing that, he has to prove to his fitness to the coach and manager of the team. Rayne has been playing practice matches for the past few days. He's played N practice matches in all.

He wants to convince the coach and the manager that he's improved over time and that his injury no longer affects his game. To increase his chances of getting back into the team, he's decided to show them stats of any 2 of his practice games. The coach and manager will look into the goals scored in both the games and see how much he's improved. If the number of goals scored in the 2nd game(the game which took place later) is greater than that in 1st, then he has a chance of getting in. Tell Rayne what is the maximum improvement in terms of goal difference that he can show to maximize his chances of getting into the team. If he hasn't improved over time, he's not fit to play. Scoring equal number of goals in 2 matches will not be considered an improvement. Also, he will be declared unfit if he doesn't have enough matches to show an improvement.

**Note:** Large input data. Use faster I/O methods. Prefer scanf,printf over cin/cout.

### Input Format

- The first line of the input contains a single integer TTT, the number of test cases.

- Each test case begins with a single integer NNN, the number of practice matches Rayne has played.

- The next line contains NNN integers. The ithi^{th}ith integer, gig_igi​, on this line represents the number of goals Rayne scored in his ithi^{th}ith practice match. The matches are given in chronological order i.e. j>ij > ij>i means match number jjj took place after match number iii.

### Output Format

For each test case output a single line containing the maximum goal difference that Rayne can show to his coach and manager. If he's not fit yet, print "UNFIT".

### Constraints

- 1≤T≤101 \leq T \leq 101≤T≤10

- 1≤N≤1000001 \leq N \leq 1000001≤N≤100000

- 0≤gi≤10000000 \leq g_i \leq 10000000≤gi​≤1000000 (Well, Rayne's a legend! You can expect him to score so many goals!)

### Sample 1:

Input

Output

```
3
6
3 7 1 4 2 4
5
5 4 3 2 1
5
4 3 2 2 3
```

```
4
UNFIT
1
```

### Explanation:

In the first test case, Rayne can choose the first and second game. Thus he gets a difference of 7-3=4 goals. Any other pair would give him a lower improvement.
In the second test case, Rayne has not been improving in any match. Thus he's declared UNFIT.
