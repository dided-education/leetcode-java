package easy._1859_Sorting_the_Sentence;

import annotations.Easy;

@Easy
public class Solution3 {

    public String sortSentence(String s) {
        String[] words = s.split(" ");
        String[] answer = new String[words.length];

        for (int i = 0; i < words.length; i++) {
            String x = words[i];
            int n = x.charAt(x.length() - 1) - '0';
            answer[n - 1] = x.substring(0, x.length() - 1);
        }

        return String.join(" ", answer);
    }
}
