class Solution {
    public int minEatingSpeed(int[] piles, int h) 
    {
        int low=1;
        int high=0;
        for(int i=0;i<piles.length;i++)
        {
            high=Math.max(high,piles[i]);
        }
        while(low<high)
        {
            int mid=low+(high-low)/2;
            int reqH=0;
            for(int i=0;i<piles.length;i++)
            {
                reqH+=(piles[i]+mid-1)/mid;
            }
            if(reqH<=h)
            {
                high=mid;
            }
            else
            {
                low=mid+1;
            }
        }
        return low;
        
    }
}