class Solution {
    public boolean searchMatrix(int[][] matrix, int target) 
    {
        int m=matrix.length;
        int n=matrix[0].length;
        int low=0;
        int high=m*n-1;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            int rowI=mid/n;
            int colmI=mid%n;
            if(matrix[rowI][colmI]==target)
            {
                return true;
            }
            else if(matrix[rowI][colmI]<target)
            {
                low=mid+1;
            }
            else
            {
                high=mid-1;
            }
        }
        return false;
        
    }
}