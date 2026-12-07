class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i: nums)
            map.put(i, map.getOrDefault(i, 0) + 1);

        List<Integer>[] bucket = new List[nums.length + 1];
        
        for (Map.Entry<Integer, Integer> i: map.entrySet()) {
            if (bucket[i.getValue()] == null) {
                bucket[i.getValue()] = new ArrayList<>();
            }
            bucket[i.getValue()].add(i.getKey());
        }

        int[] result = new int[k];
        int index = 0;
        for (int i = bucket.length - 1; i >= 0; i--) {
            if (bucket[i] == null) continue;
            for (int val: bucket[i]) {
                if (index == k) return result;
                result[index++] = val;
            }
        }

        return result;
    }
}