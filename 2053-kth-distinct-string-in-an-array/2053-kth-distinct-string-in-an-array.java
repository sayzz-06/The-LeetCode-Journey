class Solution {
    public String kthDistinct(String[] arr, int k) 
    {
        int count=0,no=0;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr.length;j++)
            {
                if(arr[i].equals(arr[j]))
                no++;
            }
            if(no==1)
            {
                count++;
            }
            no=0;
            if(count==k)
            return arr[i];
        }
        return "";
    }
}