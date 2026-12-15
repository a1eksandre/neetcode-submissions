class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i : nums) {
            seen.merge(i, 1, Integer::sum);
        }
        return seen.entrySet()
            .stream()
            .sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))
            .limit(k)
            .mapToInt(Map.Entry::getKey)
            .toArray();
    }
}