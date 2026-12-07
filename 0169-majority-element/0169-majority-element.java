class Solution {
    public int majorityElement(int[] nums) {
        int value = 0;
        int counter = 0;

        for (int i: nums) {
            if (counter == 0) value = i;
            counter += (value == i) ? 1 : -1;
        }

        return value;
    }
}