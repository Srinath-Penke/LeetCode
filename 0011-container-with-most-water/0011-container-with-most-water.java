class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int l = 0, r = n - 1;

        int val = 0;
        int best = 0;
        while (l < r) {
            int min = Math.min(height[l], height[r]);
            val = min * (r - l);
            best = Math.max(best, val);

            while (l < r && height[l] <= min) l++;
            while (l < r && height[r] <= min) r--;
        }

        return best;
    }
}