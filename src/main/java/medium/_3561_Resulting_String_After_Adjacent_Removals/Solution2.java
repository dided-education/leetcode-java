package medium._3561_Resulting_String_After_Adjacent_Removals;

import annotations.Medium;

import java.util.ArrayDeque;
import java.util.Deque;

@Medium
public class Solution2 {

    public String resultingString(String s) {
        Deque<Character> characters = new ArrayDeque<>();

        for (int i = 0; i < s.length(); ++i) {
            char ch = s.charAt(i);
            if (characters.size() == 0) {
                characters.push(ch);
            } else {
                int diff = Math.abs(characters.peek() - ch);

                if (diff == 1 || diff == 25) {
                    characters.pop();
                } else {
                    characters.push(ch);
                }
            }
        }

        StringBuilder answer =  new StringBuilder();
        for (char ch: characters) {
            answer.append(ch);
        }

        return answer.reverse().toString();
    }
}
