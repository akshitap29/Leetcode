class Solution {
    public int shipWithinDays(int[] weights, int days) 
    {
        int low=Arrays.stream(weights).max().getAsInt();
        int high=0;
        for(int i=0;i<weights.length;i++)
        {
            high+=weights[i];
        }
        while(low<high)
        {
            int mid=low+(high-low)/2;
            int daysReq=1;
            int currWeight=0;
            for(int i=0;i<weights.length;i++)
            {
                if(currWeight+weights[i]<=mid)
                {
                    currWeight+=weights[i];
                }
                else
                {
                    daysReq++;
                    currWeight=weights[i];
                }
            }
            if(daysReq<=days)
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