package org.akhil;

public class Solution {
    // Here the first thought (i.e. bruteforce) will be to use take, not-take approach and try to explore all combinations of the empty spaces
    // by placing food basket and not placing the food basket. And from all those combinations where all hamsters can be fed take the minimum one.
    // This approach will give the answer but the time complexity will be exponention (consider we have x empty spaces then the time complexity will go till O(2^X)) i.e. exponention. Which will give us TLE.

    // Now to improve the solution if we go through some text cases then we can observe that if we are at ith index and it is a hamster,
    // then we can place food basket at either side(i-1 or i+1), but if we place the basket at i+1, it might also feed the next hamster which can be present at i+2nd index.
    // hence placing the food basket at i+1th index is alway better.
    // hence we will go greedy here and place the baskets at i+1th index hoping that it is going to feed two hamsters at the same time and
    // minimizing the overall baskets required.
    // O(N)/O(1)
    public int minimumBuckets(String hamsters) {
        int count = 0;
        int i = 0;
        int n = hamsters.length();

        while (i < n) {
            char ch = hamsters.charAt(i);

            if (ch == 'H') {  // if it is an hamster then place a basket
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    count++;
                    i = i + 3;   // ith is current index, i+1 we placed a basket, i+2nd hamster if present is already fed because of the basket.
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') { // 2nd choice
                    count++;
                    i++;
                } else {
                    return -1;
                }
            } else {    // if it is not a hamster then move ahead
                i++;
            }
        }
        return count;
    }

}
