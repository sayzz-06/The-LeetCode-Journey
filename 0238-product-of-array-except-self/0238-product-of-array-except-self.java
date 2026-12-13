class Solution {
    public int[] productExceptSelf(int[] nums)
    {
        int i;
        int[] suf=new int[nums.length];
        int[] pre=new int[nums.length];
        int[] ans=new int[nums.length];
        suf[nums.length-1]=nums[nums.length-1];
        pre[0]=nums[0];
        for(i=1;i<nums.length;i++)//pre
        {
            pre[i]=nums[i]*pre[i-1];
        }
        for(i=nums.length-2;i>=0;i--)
        {
            suf[i]=nums[i]*suf[i+1];
        }
        for(i=0;i<nums.length;i++)
        {
            if(i==0)
            ans[i]=suf[i+1];
            else if(i==nums.length-1)
            ans[i]=pre[i-1];
            else
            ans[i]=pre[i-1]*suf[i+1];

        }
        return ans;
    }
};