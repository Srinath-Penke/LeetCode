class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> result = new ArrayList<>();

        for (int num: nums) {
            int i = Math.abs(num) - 1;
            if (nums[i] < 0) result.add(i + 1);
            nums[i] *= -1;
        }

        return result;
    }
}