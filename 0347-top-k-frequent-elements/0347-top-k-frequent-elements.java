
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums)
            map.put(num, map.getOrDefault(num, 0) + 1);

        List<Integer>[] bucket = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int freq = entry.getValue();

            if (bucket[freq] == null)
                bucket[freq] = new ArrayList<>();

            bucket[freq].add(entry.getKey());
        }

        int index = 0;
        int[] result = new int[k];
        for (int i = bucket.length - 1; i >= 0; i--) {

            if (bucket[i] == null) continue;

            for (int num : bucket[i]) {
                if (index == k) return result;
                result[index++] = num;
            }
        }

        return result;
    }
}
