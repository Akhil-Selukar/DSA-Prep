package org.akhil;

public class Solution {
    // Solution - 1 Bruteforce (TLE)
    // O(NlogN)/O(N)
    // public int bulbSwitch(int n) {
    //     boolean[] bulbs = new boolean[n+1];

    //     for(int i=1; i<=n; i++){
    //         for(int j=i; j<=n; j=j+i){
    //             bulbs[j] = !bulbs[j];
    //         }
    //     }

    //     int result = 0;
    //     for(boolean b:bulbs){
    //         if(b){
    //             result++;
    //         }
    //     }
    //     return result;
    // }

    // -------------------------
    // Solution - 2 optimized
    // O(1)/O(1)
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
