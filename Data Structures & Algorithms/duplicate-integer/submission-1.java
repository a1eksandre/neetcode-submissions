class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> found = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (found.add(nums[i])) {
                continue;
            }
            return true;
        }
        return false;
    }
}