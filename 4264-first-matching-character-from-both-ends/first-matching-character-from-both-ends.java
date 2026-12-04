class Solution {
    public int firstMatchingIndex(String s) 
    {
       int i;
       int n=s.length();
       for(i=0;i<n;i++)
       {
            if(s.charAt(i)==s.charAt(n-i-1))
            {
                return i;
            }
       }
       return -1;
        
        
    }
}