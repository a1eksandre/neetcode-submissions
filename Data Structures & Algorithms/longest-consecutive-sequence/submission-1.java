class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length < 2) {
            return nums.length;
        }
        Set<Integer> seen = new TreeSet<>();
        for (int num : nums) {
            seen.add(num);
        }

        int max = 0;
        int tmp = 0;
        int prev = Integer.MIN_VALUE;
        for (int n : seen) {
            if (prev + 1 == n) {
                tmp++;
            } else {
                max = Math.max(max, tmp);
                tmp = 0;
            }
            prev = n;
        }
        return Math.max(max, tmp) + 1;
    }
}
