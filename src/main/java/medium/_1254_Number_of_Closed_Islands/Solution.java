package medium._1254_Number_of_Closed_Islands;

import annotations.Medium;

@Medium
class Solution {

    public int closedIsland(int[][] grid) {
        int counter = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0 && isClosed(i, j, grid)) {
                    counter++;
                }
            }
        }

        return counter;
    }

    public boolean isClosed(int i, int j, int[][] grid) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length) {
            return false;
        }
        if (grid[i][j] == 1) {
            return true;
        }
        grid[i][j] = 1; // visited, turn into water
        return isClosed(i + 1, j, grid) & isClosed(i, j + 1, grid) &
                isClosed(i - 1, j, grid) & isClosed(i, j - 1, grid);
        // we have to use &. Because we need to turn into water all 4 sides
    }
}