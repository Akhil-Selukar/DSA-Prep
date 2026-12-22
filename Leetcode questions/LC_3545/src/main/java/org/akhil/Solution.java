package org.akhil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }

        List<Integer> freqList = new ArrayList<>();
        for(int f:freq){
            if(f > 0){
                freqList.add(f);
            }
        }

        Collections.sort(freqList);

        int result = 0;
        while(freqList.size() > k){
            result = result + freqList.remove(0);
        }

        return result;
    }
}
