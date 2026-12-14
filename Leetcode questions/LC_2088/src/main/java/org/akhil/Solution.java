package org.akhil;

public class Solution {
    // O(M*N)/O(M*N)
    public int countPyramids(int[][] grid) {
        // first count inverted pyramids in normal grid
        int result = countInvertedPyramids(grid);

        // reverse the grid
        int rows = grid.length;
        int[][] reversed = new int[rows][];
        for (int i = 0; i < rows; i++) {
            reversed[i] = grid[rows - 1 - i];
        }

        // calculate inverted pyramids in reversed grid this will give us upright pyramids
        result += countInvertedPyramids(reversed);

        return result;
    }


    // the logic here is a cell can be apex of an pyramid (inverted) only if all the below conditions are satisfied
    // 1. the value in that cell is 1
    // 2. the value in cell exactly above is 1
    // 3. the cell to the left up and right up side to this cell is apex of some other pyramid.
    //
    // Now if all above conditions are satisfied then how can we calculate the number of pyramids foumed with this cell as apex
    // well simple observation here well tell you the number of pyramids formed with a cell as apex are (height - 1) (i.e. height of the largest pyramid which can be formed with that cell as apes -  1)
    // So we need height at that cell now. So to calculate height we need to move upward (as we are working with inverted pyramids)
    // we can move upward till we have valid cells. Now this can be done at max till the minimum height of pyramids to the top left and top right of current cell.
    // hence height will be the Min(height of left up pyramid, height of right up pyramid) + 1. The +1 because of the height addition due to this cell.
    private int countInvertedPyramids(int[][] original) {
        int rows = original.length;
        int cols = original[0].length;

        // we need clone because original we need to reverse to get upright pyramids as well.
        int[][] grid = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for(int j=0; j<cols; j++){
                grid[i][j] = original[i][j];
            }
        }

        int result = 0;

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols - 1; j++) {
                if (grid[i][j] == 1 && grid[i - 1][j] >= 1) {
                    grid[i][j] = Math.min(grid[i - 1][j - 1], grid[i - 1][j + 1]) + 1;
                    result = result + grid[i][j] - 1;
                }
            }
        }

        return result;
    }
}
