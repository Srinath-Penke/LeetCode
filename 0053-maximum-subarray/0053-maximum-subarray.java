class Solution {
    public int maxSubArray(int[] nums) {
        int best = Integer.MIN_VALUE;
        int sum = 0;

        for (int i : nums) {
            sum = Math.max(i, sum + i);
            best = Math.max(sum, best);
        }

        return best;
    }
}