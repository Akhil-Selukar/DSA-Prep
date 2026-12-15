package org.akhil;

import java.util.ArrayList;
import java.util.List;

// TC -> O(M*N) (Even we consider recursion still each cell will be visited only once hence O(M*N))
// SC -> O(M*N) because of recursion stack.
public class Solution {
    int[][] directions = {{1,0}, {-1,0}, {0,1}, {0,-1}};

    public int[][] findFarmland(int[][] land) {
        int rows = land.length;
        int cols = land[0].length;

        List<int[]> tempResult = new ArrayList<>();

        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(land[i][j] == 1){    //if this is a start of a farmland
                    int startRow = i;
                    int startCol = j;

                    // this is array because we want mutable value which will be changed in the helper and accessed here
                    int[] endRow = {-1};
                    int[] endCol = {-1};

                    helper(land, i, j, endRow, endCol);
                    tempResult.add(new int[]{startRow, startCol, endRow[0], endCol[0]});
                }
            }
        }

        // form the required 2D array result;
        int[][] result = new int[tempResult.size()][4];
        for(int i = 0; i<tempResult.size(); i++){
            result[i] = tempResult.get(i);
        }

        return result;
    }


    private void helper(int[][] land, int currRow, int currCol, int[] endRow, int[] endCol){
        // mark this cell i.e. the one we are on as visited (setting it as 0) so that it can not be visited again
        land[currRow][currCol] = 0;

        // compute the endIndex of farmLand (this will be the max length we can go away from start)
        endRow[0] = Math.max(endRow[0], currRow);   // this is the place where we are mutating the value hence we took array
        endCol[0] = Math.max(endCol[0], currCol);

        // explore all directions of this cell to expand the farm land
        for(int[] direction:directions){
            int newRow = currRow + direction[0];
            int newCol = currCol + direction[1];

            if(newRow >=0 && newCol >=0 && newRow < land.length && newCol < land[0].length && land[newRow][newCol] == 1){
                helper(land, newRow, newCol, endRow, endCol);
            }
        }
    }
}