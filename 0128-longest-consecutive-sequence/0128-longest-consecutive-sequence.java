class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int i : nums) seen.add(i);

        int best = 0;
        for (int i: seen) {
            if (seen.contains(i - 1)) continue;
                seen.add(i);
            int len = 1;
            while (seen.contains(i + len)) len++;

            best = Math.max(best, len);
        }

        return best;
    }
}