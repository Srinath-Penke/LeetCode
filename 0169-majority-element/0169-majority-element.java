class Solution {
    public int majorityElement(int[] nums) {
        int val = nums[0];
        int counter = 0;

        for (int i: nums) {
            if (i == val) counter++;
            else counter--;
            
            if (counter < 0) {
                val = i;
                counter = 1;
            }
        }

        return val;
    }
}