package week2;
import java.util.*;
class Solution {
    public int maxSumMinProduct(int[] arr) {
        int pse [] = previousSmaller(arr);
        int nse [] = nextSmaller(arr);
        long ans = 0;
        
        
        long preSum[] = new long[arr.length];
        preSum[0] = arr[0];
        for(int i=1;i<arr.length;i++)
        {
            preSum[i] = arr[i]+preSum[i-1];
            
        }
        for(int i=0;i<arr.length;i++)
        {
            long sum = 0;
            int left = pse[i]+1;
            int right = nse[i]-1;

            if(left>0)
            {
                sum = preSum[right] - preSum[left-1];
            }
            else
            {
                sum = preSum[right];
            }

            long minProduct = (long)arr[i]*sum;
            ans = Math.max(ans, minProduct);

        }
        return (int)(ans%1000000007);
        



    }
    public int [] previousSmaller(int [] arr)
    {
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        int [] pse = new int[n];

        for(int i=0;i<n;i++)
        {
            while(!st.isEmpty() && arr[st.peek()] >= arr[i])
            {
                st.pop();

            }
            if(st.isEmpty())
            {
                pse[i] = -1;

            }
            else
            {
                pse[i] = st.peek();
            }

            st.push(i);

        }
        return pse;

    }
    public int [] nextSmaller(int [] arr)
    {
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        int [] nse = new int[n];

        for(int i=n-1;i>=0;i--)
        {
            while(!st.isEmpty() &&  arr[st.peek()]> arr[i])
            {
                st.pop();

            }

            if(st.isEmpty())
            {
                nse[i] = n;
            }
            else
            {
                nse[i] = st.peek();
            }
            
            st.push(i);

        }

        return nse;


    }
}