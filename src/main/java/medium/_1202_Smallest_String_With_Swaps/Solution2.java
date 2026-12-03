package medium._1202_Smallest_String_With_Swaps;

import annotations.Medium;

import java.util.*;

@Medium
public class Solution2 {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int[] groupArray = new int[s.length()];
        Map<Integer, Set<Integer>> groupIndexes = new TreeMap<>();

        int groupNext = 1;
        for (var pair : pairs) {
            int first = pair.get(0);
            int second = pair.get(1);

            if (groupArray[first] == 0 && groupArray[second] == 0) {
                groupArray[first] = groupNext;
                groupArray[second] = groupNext;

                groupNext++;
            } else if (groupArray[first] == 0) {
                groupArray[first] = groupArray[second];
            } else if (groupArray[second] == 0) {
                groupArray[second] = groupArray[first];
            } else {
                int g1 = groupArray[first];
                int g2 = groupArray[second];

                if (g1 != g2) {
                    for (int i = 0; i < groupArray.length; i++) {
                        if (groupArray[i] == g2) {
                            groupArray[i] = g1;
                        }
                    }
                }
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
        List<Integer> indexes = List.copyOf(indexesSet);
        //System.out.println(indexes);
        //System.out.println(Arrays.toString(chars));

        for (int i = 0; i < indexes.size() - 1; ++i) {
            for (int j = i + 1; j < indexes.size(); ++j){
                if (chars[indexes.get(i)] > chars[indexes.get(j)]) {
                    char temp = chars[indexes.get(i)];
                    chars[indexes.get(i)] = chars[indexes.get(j)];
                    chars[indexes.get(j)] = temp;
                }
            }
        }
        //System.out.println(Arrays.toString(chars));
    }
}
