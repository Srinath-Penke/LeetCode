class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int prev1, prev2, curr;
        prev1 = cost[0];
        prev2 = cost[1];

        for (int i = 2; i < cost.length; i++) {
            curr = cost[i] + Math.min(prev1, prev2);
            prev1 = prev2;
            prev2 = curr;
        }

        return Math.min(prev1, prev2);
    }
}