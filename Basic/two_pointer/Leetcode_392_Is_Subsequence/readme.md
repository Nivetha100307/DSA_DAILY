# LeetCode 392 – Is Subsequence

**Topic:** Strings | **Pattern:** Two Pointers | **Difficulty:** Easy

### 1. How to Think?
- Check whether all characters of `s` appear in `t` in the same order.
- Characters don't need to be continuous.
- Use two pointers: `i` for `s`, `j` for `t`.

### 2. Approach
1. Initialize both pointers to `0`.
2. Compare `s[i]` and `t[j]`.
3. If they match, increment `i`.
4. Always increment `j`.
5. If `i == s.length()`, all characters are matched.
6. Return `i == s.length()`.

### 3. Example

```text
s = "abc"
t = "ahbgdc"

a → Match
h → Skip
b → Match
g → Skip
d → Skip
c → Match

Output: true
```

### 4. Complexity
- **Time:** O(n) – Traverse string `t` once.
- **Space:** O(1) – Uses only two pointers.

### 5. Remember
- Match → Move both pointers.
- No match → Move only `j`.
- All characters of `s` matched → Return `true`.

**Pattern:** Two Pointers (Same Direction)
