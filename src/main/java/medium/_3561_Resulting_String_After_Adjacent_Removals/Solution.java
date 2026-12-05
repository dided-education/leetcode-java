package medium._3561_Resulting_String_After_Adjacent_Removals;

import annotations.Medium;

import java.util.ArrayDeque;
import java.util.Deque;

@Medium
public class Solution {

    public String resultingString(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : s.toCharArray()) {
            if (stack.isEmpty()) {
                stack.push(ch);
            } else {
                int peek = stack.peek();
                if (peek - ch == -1 || peek - ch == 1 || peek - ch == 25 || peek - ch == -25) {
                    stack.pop();
                } else {
                    stack.push(ch);
                }
            }

        }

        int n = stack.size();
        char[] result = new char[n];
        for (int i = n - 1; i >= 0; i--) {
            result[i] = stack.pop();
        }
        return new String(result);
    }
}
