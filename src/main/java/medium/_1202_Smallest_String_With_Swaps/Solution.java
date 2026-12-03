package medium._1202_Smallest_String_With_Swaps;

import annotations.Medium;

import java.util.*;

@Medium
public class Solution {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int[] groupArray = new int[s.length()];
        Map<Integer, Set<Integer>> groupIndexes = new TreeMap<>();

        Map<Integer, Integer> merged = new HashMap<>(); // oldGroup -> newGroup
        int groupNext = 1;

        for (var pair : pairs) {
            int first = pair.get(0);
            int second = pair.get(1);

            int g1 = resolve(merged, groupArray[first]);
            int g2 = resolve(merged, groupArray[second]);

            if (g1 == 0 && g2 == 0) {
                groupArray[first] = groupNext;
                groupArray[second] = groupNext;
                groupNext++;
            } else if (g1 == 0) {
                groupArray[first] = g2;
            } else if (g2 == 0) {
                groupArray[second] = g1;
            } else if (g1 != g2) {
                merged.put(g2, g1);
            }
        }

        for (int i = 0; i < groupArray.length; i++) {
            if (groupArray[i] == 0) {
                continue;
            }
            groupArray[i] = resolve(merged, groupArray[i]);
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

    private int resolve(Map<Integer, Integer> merged, int group) {
        int root = group;
        while (merged.containsKey(root)) {
            root = merged.get(root);
        }
        while (group != root) {          // сжатие цепочки
            int next = merged.get(group);
            merged.put(group, root);
            group = next;
        }
        return root;
    }
}
