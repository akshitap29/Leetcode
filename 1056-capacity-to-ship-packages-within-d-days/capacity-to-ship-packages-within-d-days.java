class Solution {
    public int shipWithinDays(int[] weights, int days) 
    {
        int low=0;
        int high=0;
        for(int i=0;i<weights.length;i++)
        {
            low=Math.max(weights[i],low);
            high+=weights[i];
        }
        while(low<high)
        {
            int mid=low+(high-low)/2;
            int currentWeight=0;
            int daysRequired=1;
            for(int i=0;i<weights.length;i++)
            {
                if(currentWeight+weights[i]<=mid)
                {
                    currentWeight+=weights[i];
                }
                else
                {
                    daysRequired++;
                    currentWeight=weights[i];
                }
            }
            if(daysRequired>days)
            {
                low=mid+1;
            }
            else
            {
                high=mid;
            }
        }
        
        return low;

    }
}