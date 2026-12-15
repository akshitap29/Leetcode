class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) 
    {
        int start=newInterval[0];
        int end=newInterval[1];
        List<int[]> result=new ArrayList<>();
        for(int i=0;i<intervals.length;i++)
        {
            if(intervals[i][1]<start)
            {
                int[] arr={intervals[i][0],intervals[i][1]};
                result.add(arr);
            }
            else if(intervals[i][0]<=end)
            {
                start=Math.min(intervals[i][0],start);
                end=Math.max(intervals[i][1],end);
            }
            else 
            {
                int[] arr={start,end};
                result.add(arr);
                for(int j=i;j<intervals.length;j++)
                {
                    int[] remain={intervals[j][0],intervals[j][1]};
                    result.add(remain);
                }
                return result.toArray(new int[0][]);
            }
        }
        int[] arr={start,end};
        result.add(arr);
        return result.toArray(new int[0][]);
       
        
    }
}