class Solution {
    public boolean isPrefixString(String s, String[] words) 
    {
        int i=0;
        for(int j=0;j<words.length;j++)
        {
            if(s.regionMatches(i,words[j],0,words[j].length()))
            {
                i+=words[j].length();
                if(i==s.length())
                {
                    return true;
                }
            }
            else
            {
                return false;
            }
        }
        
        
            return false;
        
        
    }
}