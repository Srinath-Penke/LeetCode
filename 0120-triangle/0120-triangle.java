class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int r = triangle.size();

        int[] dp = new int[r];
        for (int i = 0; i < r; i++)
            dp[i] = triangle.get(r - 1).get(i);

        for (int i = r - 2; i >= 0; --i) {
            List<Integer> row = triangle.get(i);
            for (int j = 0; j < row.size(); j++)
                dp[j] = row.get(j) + Math.min(dp[j], dp[j + 1]);
        }
        return dp[0];
    }
}