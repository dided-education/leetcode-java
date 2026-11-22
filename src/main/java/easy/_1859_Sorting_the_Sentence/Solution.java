package easy._1859_Sorting_the_Sentence;

import annotations.Easy;

import java.util.Arrays;

@Easy
public class Solution {

    public String sortSentence(String s) {
        String[] words = s.split(" ");

        Arrays.sort(words, (word1, word2) -> {
            int number1 = word1.charAt(word1.length() - 1) - '0';
            int number2 = word2.charAt(word2.length() - 1) - '0';

            return Integer.compare(number1, number2);
        });

        for (int i = 0; i < words.length; ++i) {
            words[i] = words[i].substring(0, words[i].length() - 1);
        }

        return String.join(" ", words);
    }
}
