class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums) {
            count.merge(num, 1, Integer::sum);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> pq =
            new PriorityQueue<>(Map.Entry.comparingByValue());
        count.entrySet().forEach(e -> {
            pq.offer(e);
            if (pq.size() > k) {
                pq.poll();
            }
        });
        return pq.stream().mapToInt(Map.Entry::getKey).toArray();
    }
}