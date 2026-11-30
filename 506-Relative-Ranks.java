import java.util.*;

class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(score[b], score[a]));
        String[] medals = {"Gold Medal", "Silver Medal", "Bronze Medal"};
        String[] result = new String[n];
        for (int i = 0; i < n; i++) {
            result[order[i]] = i < 3 ? medals[i] : String.valueOf(i + 1);
        }
        return result;
    }
}