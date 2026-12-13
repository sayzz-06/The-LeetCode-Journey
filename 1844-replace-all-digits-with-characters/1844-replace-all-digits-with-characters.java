class Solution {
    public String replaceDigits(String s) 
    {
        int i;
        StringBuilder sb = new StringBuilder(s);
        for(i=1;i<sb.length();i=i+2)
        {
            sb.setCharAt(i,(char)(sb.charAt(i-1)+sb.charAt(i)-'0'));
        }
        return sb.toString();
        
    }
}