# Chef and Subarray Practice Problem in 1000 to 1400 difficulty problems

| Field | Value |
|-------|-------|
| **Platform** | CodeChef |
| **Language** | java |
| **Solved On** | 2026-12-01 |

---

## Problem Statement

### Chef and Subarray

Chef loves research! Now he is looking for subarray of maximal length with non-zero product.

Chef has an array **A** with **N** elements: **A1**, **A2**, ..., **AN**. 

Subarray **Aij** of array **A** is elements from index **i** to index **j**: **Ai**, **Ai+1**, ..., **Aj**. 

Product of subarray **Aij** is product of all its elements (from **ith** to **jth**). 

### Input

- First line contains sinlge integer **N** denoting the number of elements.

- Second line contains **N** space-separated integers **A1**, **A2**, ..., **AN** denoting the elements of array. 

 

### Output

- In a single line print single integer - the maximal length of subarray with non-zero product. 

 

### Constraints

- **1** ≤ **N** ≤ **100000**

- **0** ≤ **Ai** ≤ **10000**

 

### Sample 1:

Input

Output

```
6
1 0 2 3 0 4
```

```
2
```

### Explanation:

For the first sample subarray is: {2, 3}. 

### Sample 2:

Input

Output

```
1
0
```

```
0
```

### Explanation:

For the second sample there are no subbarays with non-zero product. 

### Sample 3:

Input

Output

```
3
1 0 1
```

```
1
```

### Explanation:

For the third sample subbarays is {1}, (the first element, or the third one).
