class Solution {
    public int[] productExceptSelf(int[] nums) {
        int p = 1, z = 0;
        for (int num : nums) {
            if (num == 0) {
                if (z < 1) {
                    z++;
                    continue;
                } else {
                    z++;
                    p = 0;
                    break;
                }
            }
            p *= num;
        }

        int[] result = new int[nums.length];
        for (int i = 0; i < result.length; i++) {
            if (z > 1) {
                result[i] = 0;
                continue;
            }
            if (nums[i] == 0) {
                result[i] = p;
            } else if (z > 0) {
                result[i] = 0;
            } else {
                result[i] = p / nums[i];
            }
        }
        return result;
    }
}
