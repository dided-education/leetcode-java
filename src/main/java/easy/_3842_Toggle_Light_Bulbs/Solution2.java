package easy._3842_Toggle_Light_Bulbs;

import annotations.Easy;

import java.util.ArrayList;
import java.util.List;

@Easy
public class Solution2 {

    private static final int SIZE = 101;

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[SIZE];

        for (int bulb: bulbs) {
            freq[bulb]++;
        }

        List<Integer> answer = new ArrayList<>();

        for (int bulb = 0; bulb < freq.length; ++bulb) {
            if (freq[bulb] % 2 == 1) {
                answer.add(bulb);
            }
        }

        return answer;
    }
}
