package org.akhil;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] count = new int[101];
        List<Integer> result = new ArrayList<>();

        for(int i=0; i<bulbs.size(); i++){
            count[bulbs.get(i)]++;
        }

        for(int i=0; i<101; i++){
            if(count[i] % 2 == 1){
                result.add(i);
            }
        }

        return result;
    }
}
