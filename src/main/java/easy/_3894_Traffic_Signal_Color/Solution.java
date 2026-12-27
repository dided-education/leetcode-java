package easy._3894_Traffic_Signal_Color;

import annotations.Easy;

@Easy
public class Solution {

    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        } else if (timer == 30) {
            return "Orange";
        } else if (30 < timer && timer <= 90) {
            return "Red";
        }

        return "Invalid";
    }
}
