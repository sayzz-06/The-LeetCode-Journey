class Solution {
    public int minimumAverageDifference(int[] nums) 
    {
        long i,min=Long.MAX_VALUE,ans=0;
        long[] sum=new long[nums.length];
        sum[0]=nums[0];
        for(i=1;i<nums.length;i++)
        sum[(int)i]=sum[(int)(i-1)]+nums[(int)i];
        for(i=0;i<nums.length;i++)
        {
            long left=sum[(int)i]/(i+1);
            long right=(nums.length-1-i<=0)? 0:((sum[nums.length - 1] - sum[(int)i]) / (nums.length-i-1));
            long diff=Math.abs(left-right);
            if(min>diff){
                min=diff;
                ans=i;
            }
        }
        return (int)ans;
    }
}