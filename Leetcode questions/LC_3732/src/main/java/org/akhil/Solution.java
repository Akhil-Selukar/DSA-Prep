package org.akhil;

import java.util.Arrays;

public class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        int num1 = 0;
        int num2 = 0;

        if(Math.abs(nums[0]) >= Math.abs(nums[n-1])){
            num1 = nums[0];
            if(Math.abs(nums[1]) >= Math.abs(nums[n-1])){
                num2 = nums[1];
            } else {
                num2 = nums[n-1];
            }
        } else {
            num1 = nums[n-1];
            if(Math.abs(nums[0]) >= Math.abs(nums[n-2])){
                num2 = nums[0];
            } else {
                num2 = nums[n-2];
            }
        }
        return (long) Math.abs(num1) * Math.abs(num2) * 100000;
    }
}
