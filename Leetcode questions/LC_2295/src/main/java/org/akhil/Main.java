package org.akhil;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 4, 6};
        int[][] operations = new int[][]{{1, 3}, {4, 7}, {6, 1}};

        Solution solution = new Solution();
        System.out.println(Arrays.toString(solution.arrayChange(nums, operations)));
    }
}