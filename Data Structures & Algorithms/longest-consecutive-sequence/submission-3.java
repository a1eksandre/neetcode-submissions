class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            seen.add(num);
        }

        int max = 0;
        for (int num : seen) {
            if (!seen.contains(num - 1)) {
                int l = 1;
                while (seen.contains(num + 1)) {
                    l++;
                    num++;
                }
                max = Math.max(max, l);
            }
        }
        return max;
    }
}
