package medium._1992_Find_All_Groups_of_Farmland;

import annotations.Medium;

import java.util.ArrayList;
import java.util.List;

@Medium
public class Solution {

    public int[][] findFarmland(int[][] land) {
        List<int[]> groups = new ArrayList<>();

        for (int i = 0; i < land.length; ++i) {
            for (int j = 0; j < land[0].length; j++) {
                if (land[i][j] == 1) {
                    int r1 = i;
                    int l1 = j;
                    int r2 = bottom(land, i, j);
                    int l2 = right(land, i, j);

                    fillRect(land, r1, l1, r2, l2);

                    groups.add(new int[]{r1, l1, r2, l2});
                }
            }
        }

        return groups.toArray(new int[groups.size()][]);
    }

    public int bottom(int[][] land, int i, int j) {
        if (i + 1 == land.length || land[i + 1][j] == 0) {
            return i;
        }
        return bottom(land, i + 1, j);
    }

    public int right(int[][] land, int i, int j) {
        if (j + 1 == land[0].length || land[i][j + 1] == 0) {
            return j;
        }
        return right(land, i, j + 1);
    }

    public void fillRect(int[][] land, int r1, int l1, int r2, int l2) {
        for (int i = r1; i <= r2; ++i) {
            for (int j = l1; j <= l2; ++j) {
                land[i][j] = 2;
            }
        }
    }
}
