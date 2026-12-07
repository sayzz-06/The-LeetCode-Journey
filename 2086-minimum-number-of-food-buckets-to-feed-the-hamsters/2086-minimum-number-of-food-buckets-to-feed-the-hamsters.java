
class Solution {
    public int minimumBuckets(String h) {
        int n=h.length(),c=0;
        char[] a=h.toCharArray();
        for(int i=0;i<n;i++){
            if(a[i]=='H'){
                if(i>0&&a[i-1]=='B') continue;
                if(i+1<n&&a[i+1]=='.'){
                    a[i+1]='B';
                    c++;
                }
                else if(i>0&&a[i-1]=='.'){
                    a[i-1]='B';
                    c++;
                }
                else return -1;
            }
        }
        return c;
    }
}
