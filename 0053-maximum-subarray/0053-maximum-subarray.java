class Solution {
    public int maxSubArray(int[] nums)
    {
        int max=Integer.MIN_VALUE,i,sum=0;
        for(i=0;i<nums.length;i++)
        {
            sum=sum+nums[i];
            max=Math.max(max,sum);
            if(sum<0)
            sum=0;
        }
        return max;
    }
}