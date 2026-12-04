class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int r = triangle.size();
        List<Integer> lastRow = triangle.get(r - 1);
        int c = lastRow.size();

        int[] dp = new int[c];
        for (int i = 0; i < c; i++)
            dp[i] = lastRow.get(i);

        for (int i = r - 2; i >= 0; --i) {
            List<Integer> row = triangle.get(i);
            for (int j = 0; j < row.size(); j++)
                dp[j] = row.get(j) + Math.min(dp[j], dp[j + 1]);
        }
        return dp[0];
    }
}