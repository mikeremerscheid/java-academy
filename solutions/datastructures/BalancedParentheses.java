package datastructures;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 35: BALANCED PARENTHESES. See lessons/35.md. */
public class BalancedParentheses {
    public static boolean isBalanced(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            // Opening bracket: push the CLOSER we will expect later.
            if (c == '(')      stack.push(')');
            else if (c == '{') stack.push('}');
            else if (c == '[') stack.push(']');

            // Closing bracket: must match the expected closer on top.
            else if (c == ')' || c == '}' || c == ']') {
                // Empty stack means a closer appeared with no opener.
                if (stack.isEmpty() || stack.pop() != c) return false;
            }
            // Any other character is ignored.
        }
        // Leftover entries mean an opener was never closed.
        return stack.isEmpty();
    }
}
