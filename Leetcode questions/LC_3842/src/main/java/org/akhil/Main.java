package org.akhil;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> bulbs = List.of(10,30,20,10);

        Solution solution = new Solution();
        System.out.println(solution.toggleLightBulbs(bulbs));
    }
}