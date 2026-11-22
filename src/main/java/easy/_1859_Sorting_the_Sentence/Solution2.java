package easy._1859_Sorting_the_Sentence;

import annotations.Easy;

import java.util.Arrays;
import java.util.Objects;

@Easy
public class Solution2 {

    public String sortSentence(String s) {
        int n = s.length();
        String[] words = new String[10];
        StringBuilder word = new StringBuilder();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                words[ch - '0'] = word.toString();
                word.setLength(0);
            } else if (Character.isSpaceChar(ch)) {
            } else {
                word.append(ch);
            }
        }

        return String.join(" ", Arrays.stream(words).filter(Objects::nonNull).toArray(String[]::new));
    }
}
