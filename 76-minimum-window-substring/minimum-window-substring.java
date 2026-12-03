class Solution {
    public String minWindow(String s, String t) 
    {
        int left=0;
        int right=0;
        int start=0;
        int minLength=Integer.MAX_VALUE;
        int[] freq=new int[128];
        int need=t.length();
        if(s.length()<t.length())
        {
            return "";
        }
        for(int i=0;i<t.length();i++)
        {
            freq[t.charAt(i)]++;
        }
        while(right<s.length())
        {
            char ch=s.charAt(right);
            
            if(freq[ch]>0)
            {
                need--;
            }
            freq[ch]--;
            right++;
            while(need==0)
            {
                if((right-left)<minLength)
                {
                    minLength=right-left;
                    start=left;
                }
                char removed=s.charAt(left);
                freq[removed]++;
                if(freq[removed]>0)
                {
                    need++;
                }
                left++;
            }
           
        }
        if(minLength==Integer.MAX_VALUE)
        {
            return "";
        }
        return s.substring(start,start+minLength);
        
    }
}