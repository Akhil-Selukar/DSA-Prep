package org.akhil;

import java.util.HashMap;
import java.util.Map;

public class Solution {
    // O(N+M)/O(N) where N is length of nums and M is length of operations
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i], i);
        }

        for(int[] operation:operations){
            int val = operation[0];
            int newVal = operation[1];

            if(map.containsKey(val)){
                int index = map.get(val);

                map.remove(val);
                map.put(newVal, index);
            }
        }

        for(Map.Entry<Integer, Integer> entry:map.entrySet()){
            nums[entry.getValue()] = entry.getKey();
        }

        return nums;
    }
}
