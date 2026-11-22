package medium._3331_Find_Subtree_Sizes_After_Changes;

import annotations.Medium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Medium
class Solution {
    private int[] parent;
    private int[] answer;
    private List<List<Integer>> children;
    private Map<Character, Integer> ancestor;

    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = s.length();

        this.parent = parent;
        this.answer = new int[n];
        this.children = new ArrayList<>();
        this.ancestor = new HashMap<>();

        for (int i = 0; i < n; i++) {
            answer[i] = 1;
            children.add(new ArrayList<>());
        }

        for (int node = 1; node < n; node++) {
            children.get(parent[node]).add(node);
        }

        dfs(0, s);

        return answer;
    }

    private void dfs(int node, String s) {
        char ch = s.charAt(node);

        Integer prevLastCharNode = ancestor.get(ch);

        ancestor.put(ch, node);

        for (int child : children.get(node)) {
            dfs(child, s);
            answer[parent[child]] += answer[child];
        }

        if (prevLastCharNode != null) {
            ancestor.put(ch, prevLastCharNode);
            parent[node] = prevLastCharNode;
        } else {
            ancestor.remove(ch);
        }
    }
}