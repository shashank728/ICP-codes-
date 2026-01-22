package week1;

class Solution {
    public int countPrimes(int n) {
    int count = 0;
    int primeCount = 0;
    for(int i=2;i<n;i++)
    {
        int start = 2;
        while(start <= floorSqrt(i))
        {
            if(i%start==0)
            {
                count++;
            }
            start++;
        }
        if(count==0)
        {
            primeCount++;
        }
        else
        {
            count = 0;
        }

        
    }
    return primeCount;
        
    }
    public static int floorSqrt(int n)
    {
        int res = 1;
        while(res*res <= n)
        {
            res++;
        }
        return res-1;
    }
}