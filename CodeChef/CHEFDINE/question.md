# Akash and Dinner Practice Problem in 1400 to 1600 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-27 |

---

## Problem Statement

### Akash and Dinner

Akash got his money from CodeChef today, so he decided to have dinner outside.

He went to a restaurant having NNN items on the menu. The ithi^{th}ith item on the menu belongs to the *category* AiA_iAi​ and requires BiB_iBi​ time to be cooked.

Akash wants to have a *complete meal*. Thus, his meal should have **at least** KKK **distinct** *categories* of food.

The total time required to get all the food Akash orders, is the **sum** of the cooking time of all the items in the order.

Help Akash find the **minimum time** required to have a complete meal or tell if it is not possible to do so.

### Input Format

- First line will contain TTT, the number of test cases. Then the test cases follow.

- Each test case contains three lines:

The first line of each test case contains two space-separated integers NNN and KKK, denoting the number of dishes on the menu and the number of distinct categories in a complete meal.

- The second line contains NNN space-separated integers where the ithi^{th}ith integer is AiA_iAi​, denoting the category of the ithi^{th}ith dish in the menu.

- The third line contains NNN space-separated integers where the ithi^{th}ith integer is BiB_iBi​, denoting the time required to cook the ithi^{th}ith dish in the menu.

### Output Format

For each test case, output in a single line, the **minimum time** required to have a complete meal.

If it is impossible to have a complete meal, print −1-1−1 instead.

### Constraints

- 1≤T≤1001 \leq T \leq 1001≤T≤100

- 1≤N,K≤1051 \leq N,K \leq 10^51≤N,K≤105

- 1≤Ai≤1051 \leq A_i \leq 10^51≤Ai​≤105

- 0≤Bi≤1050 \leq B_i \leq 10^50≤Bi​≤105

- The sum of NNN over all test cases won't exceed 10510^5105.

### Sample 1:

Input

Output

```
4
3 1
1 2 3
2 1 3
8 3
1 3 2 2 4 1 3 5
3 3 0 1 2 4 1 4
1 1
5
1
5 3
1 1 2 2 1
1 1 0 3 5
```

```
1
3
1
-1
```

### Explanation:

**Test case 111:** Akash can choose dish with index 222 having category 222. The total time required to get the complete meal is 111.

**Test case 222:** Akash can choose dishes with index 3,5,3, 5,3,5, and 777 from the menu.

- Dish 333: The dish has category 222 and requires time 000.

- Dish 555: The dish has category 444 and requires time 222.

- Dish 777: The dish has category 333 and requires time 111.

Thus, there are 333 distinct categories and the total time to get the meal is 0+2+1=30+2+1 = 30+2+1=3. It can be shown that this is the minimum time to get the *complete meal*.

**Test case 333:** Akash can choose the only available dish having category 555. The total time required to get the complete meal is 111.

**Test case 444:** The total number of distinct categories available is 222, which is less than KKK. Thus, it is impossible to have a *complete* meal.
