class Solution {
    public int subarraySum(int[] nums, int k)
    {
        int i,count=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        int[] sum=new int[nums.length];
        sum[0]=nums[0];
        for(i=1;i<nums.length;i++)
        sum[i]=sum[i-1]+nums[i];
        map.put(0, 1);
        for(i=0;i<nums.length;i++)
        {
            if(map.containsKey(sum[i]-k))
            {
                count+=map.get(sum[i]-k);
            }
            map.put(sum[i], map.getOrDefault(sum[i], 0) + 1);
        }
        return count;
    }
}