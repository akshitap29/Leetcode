class Solution {
    public int splitArray(int[] nums, int k) 
    {
        int low=Arrays.stream(nums).max().getAsInt();
        int high=0;

        for(int i=0;i<nums.length;i++)
        {
            high+=nums[i];
        }

        
        while(low<high)
        {
            int mid=low+(high-low)/2;
            int count=1;
            int currentSum=0;
            for(int i=0;i<nums.length;i++)
            {
                if(currentSum+nums[i]<=mid)
                {
                    currentSum+=nums[i];
                }
                else
                {
                    count++;
                    currentSum=nums[i];
                }
            }
            if(count>k)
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