package easy._3842_Toggle_Light_Bulbs;

import annotations.Easy;

import java.util.ArrayList;
import java.util.List;

@Easy
public class Solution {

    private static final int SIZE = 101;

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn = new boolean[SIZE];

        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }

        List<Integer> answer = new ArrayList<>();

        for (int bulb = 0; bulb < isOn.length; ++bulb) {
            if (isOn[bulb]) {
                answer.add(bulb);
            }
        }

        return answer;
    }
}
