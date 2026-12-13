class Solution {
    public int[] sortArray(int[] nums) 
    {
        int low=0;
        int high=nums.length-1;
        divide(nums,low,high);
        return nums;
        
        
        
    }
    public void divide (int[] arr,int low,int high)
    {
        if(low>=high)
        {
            return;
        }
        int mid=low+(high-low)/2;
        
        divide(arr,low,mid);
        divide(arr,mid+1,high);
        merge(arr,low,mid,high);
    }
    public void merge(int[] arr,int low,int mid,int high)
    {
        int i=low;
        int j=mid+1;
        int k=0;
        int [] temp=new int[high-low+1];
        while(i<=mid && j<=high)
        {
            if(arr[i]<=arr[j])
            {
                temp[k]=arr[i];
                i++;
            }
            else
            {
                temp[k]=arr[j];
                j++;
            }
            k++;
        }
        while(i<=mid)
        {
            temp[k]=arr[i];
            k++;
            i++;
        }
        while(j<=high)
        {
            temp[k]=arr[j];
            k++;
            j++;
        }
        for(int x=0;x<temp.length;x++)
        {
            arr[low+x]=temp[x];
        }
    }
}