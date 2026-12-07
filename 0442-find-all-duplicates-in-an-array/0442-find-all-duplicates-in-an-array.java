class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> result = new ArrayList<>();
        Map<Integer, Integer> freq = new HashMap<>();

        for (int i: nums) freq.put(i, freq.getOrDefault(i, 0) + 1);

        for (Map.Entry<Integer, Integer> e: freq.entrySet())
            if (e.getValue() == 2) result.add(e.getKey());

        return result;
    }
}