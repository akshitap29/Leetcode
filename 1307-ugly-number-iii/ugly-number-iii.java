class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) 
    {
        long low=Math.min(a,Math.min(b,c));
        long high=(long)n*low;
        
        while(low<high)
        {
            long mid=low+(high-low)/2;
            long ans=count(mid,a,b,c);
            if(ans<n)
            {
                low=mid+1;
            }
            else
            {
                high=mid;
            }
        }
        return (int)low;
    }
    public long gcd(long a,long b)
    {
        while(b!=0)
        {
            long temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public long lcm(long a,long b)
    {
        long ans=(a/gcd(a,b))*b;
        return ans;

    }
    public long count(long mid,long a,long b,long c)
    {
        long countA=mid/a;
        long countB=mid/b;
        long countC=mid/c;
        long finalCount=(countA+countB+countC)-(mid/lcm(a,b))-(mid/lcm(b,c))-(mid/lcm(a,c))+(mid/lcm(lcm(a,b),c));
        return finalCount;
    }
}