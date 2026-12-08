class Solution {
    public int minDays(int[] bloomDay, int m, int k) 
    {
        if(bloomDay.length<(long)m*k)
        {
            return -1;
        }
        int low=Arrays.stream(bloomDay).min().getAsInt();
        int high=Arrays.stream(bloomDay).max().getAsInt();
        while(low<high)
        {
            int mid=low+(high-low)/2;
            int currFlowers=0;
            int currBouquet=0;
            for(int i=0;i<bloomDay.length;i++)
            {
                if(bloomDay[i]<=mid)
                {
                    currFlowers++;
                    if(currFlowers==k)
                    {
                        currBouquet++;
                        currFlowers=0;
                    }
                }
                else
                {
                    currFlowers=0;
                }
            }
            if(currBouquet>=m)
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