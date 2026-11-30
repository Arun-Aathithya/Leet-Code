class Solution {
    public int rob(int[] nums) {
        int skip = 0;
        int best = 0;
        for (int x : nums) {
            int next = Math.max(best, skip + x);
            skip = best;
            best = next;
        }
        return best;
    }
}