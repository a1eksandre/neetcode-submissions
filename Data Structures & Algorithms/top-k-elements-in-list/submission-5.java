class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums) {
            count.merge(num, 1, Integer::sum);
        }

        List<Integer>[] buckets = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            if (buckets[e.getValue()] == null) {
                buckets[e.getValue()] = new ArrayList<>();
            }
            buckets[e.getValue()].add(e.getKey());
        }

        int[] freq = new int[k];
        for (int i = buckets.length - 1, fi = 0; i >= 0 && fi < k; i--) {
            if (buckets[i] == null) {
                continue;
            }
            for (Integer v : buckets[i]) {
                if (fi == k) {
                    break;
                }
                freq[fi++] = v;
            }
        }
        return freq;
    }
}