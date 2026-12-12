import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long m = 100000L;
        long p1 = m * nums[n - 1] * nums[n - 2];
        long p2 = m * nums[0] * nums[1];
        long p3 = -m * nums[0] * nums[n - 1];
        return Math.max(p1, Math.max(p2, p3));
    }
}