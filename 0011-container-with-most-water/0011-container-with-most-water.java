class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int l = 0, r = n - 1;

        int val = 0;
        int best = 0;
        while (l < r) {
            if (height[l] < height[r]) {
                val = height[l] * (r - l);
                l++;
            } else {
                val = height[r] * (r - l);
                r--;
            }

            best = Math.max(best, val);
        }

        return best;
    }
}