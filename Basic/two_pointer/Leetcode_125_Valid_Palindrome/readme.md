# LeetCode 125 – Valid Palindrome

**Topic:** Strings | **Pattern:** Two Pointers | **Difficulty:** Easy

### 1. How to Think?
- Palindrome means reading the same forward and backward.
- Compare characters from both ends.
- Use two pointers: `i = 0`, `j = s.length()-1`.
- Skip spaces and special characters.
- Convert characters to lowercase before comparing.
- If characters mismatch, return `false`.

### 2. Approach
1. Initialize two pointers at opposite ends.
2. Skip non-alphanumeric characters.
3. Compare both characters in lowercase.
4. Move both pointers inward.
5. If all characters match, return `true`.

### 3. Java Solution

```java
class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;

        while (i < j) {
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(j);

            if (!Character.isLetterOrDigit(ch1)) {
                i++;
                continue;
            }

            if (!Character.isLetterOrDigit(ch2)) {
                j--;
                continue;
            }

            if (Character.toLowerCase(ch1) !=
                Character.toLowerCase(ch2)) {
                return false;
            }

            i++;
            j--;
        }
        return true;
    }
}
```

### 4. Complexity
- **Time:** O(n) – Each character is visited at most once.
- **Space:** O(1) – No extra data structures.

### 5. Remember
**Pattern: Two Pointers (Opposite Direction)**

Whenever comparing a string from the beginning and end, think of Two Pointers first.