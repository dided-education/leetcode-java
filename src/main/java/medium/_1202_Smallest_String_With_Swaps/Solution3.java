package medium._1202_Smallest_String_With_Swaps;

import annotations.Medium;

import java.util.*;

@Medium
public class Solution3 {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int[] groupArray = new int[s.length()];
        Map<Integer, Set<Integer>> groupIndexes = new TreeMap<>();

        Map<Integer, List<Integer>> members = new HashMap<>();
        int groupNext = 1;

        for (var pair : pairs) {
            int first = pair.get(0);
            int second = pair.get(1);
            if (first == second) continue;

            int g1 = groupArray[first];
            int g2 = groupArray[second];

            if (g1 == 0 && g2 == 0) {
                groupArray[first] = groupNext;
                groupArray[second] = groupNext;
                List<Integer> list = new ArrayList<>();
                list.add(first);
                list.add(second);
                members.put(groupNext, list);
                groupNext++;
            } else if (g1 == 0) {
                groupArray[first] = g2;
                members.get(g2).add(first);
            } else if (g2 == 0) {
                groupArray[second] = g1;
                members.get(g1).add(second);
            } else if (g1 != g2) {
                if (members.get(g1).size() < members.get(g2).size()) {
                    int t = g1; g1 = g2; g2 = t;
                }
                List<Integer> big = members.get(g1);
                List<Integer> small = members.remove(g2);

                for (int i : small) {
                    groupArray[i] = g1;
                }
                big.addAll(small);
            }
        }

        for (int i = 0; i < groupArray.length; ++i) {
            if (groupArray[i] == 0) {
                continue;
            }
            if (!groupIndexes.containsKey(groupArray[i])) {
                groupIndexes.put(groupArray[i], new TreeSet<>());
            }
            groupIndexes.get(groupArray[i]).add(i);
        }

        //System.out.println(Arrays.toString(groupArray));
        //System.out.println(groupIndexes);

        char[] chars = s.toCharArray();
        for (var group: groupIndexes.values()) {
            sort(chars, group);
        }

        return new String(chars);
    }

    public void sort(char[] chars, Set<Integer> indexesSet) {
        int[] count = new int[26];
        for (int index : indexesSet) {
            count[chars[index] - 'a']++;
        }

        int letter = 0;
        for (int index : indexesSet) {
            while (count[letter] == 0) letter++;
            chars[index] = (char) ('a' + letter);
            count[letter]--;
        }
    }
}
