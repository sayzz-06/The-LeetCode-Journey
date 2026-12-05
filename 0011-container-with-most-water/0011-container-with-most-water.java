class Solution {
    public int maxArea(int[] a)
    {
        int left=0,right=a.length-1,max=0;
        while(left<right)
        {
            int height=Math.min(a[left],a[right]);
            max=Math.max(max,((right-left)*height));
            if(a[left]<a[right])
            left++;
            else
            right--;
        }
        return max;
    }
}