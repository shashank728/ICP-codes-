package week2;
import java.util.*;
class Solution907 {
    public int sumSubarrayMins(int[] arr) {
        int pse [] = previousSmaller(arr);
        int nse [] = nextSmaller(arr);
        long ans = 0;
        int mod = 1000000007;
        for(int i=0;i<arr.length;i++)
        {
            long left = i - pse[i];
            long right = nse[i] - i;
            ans += arr[i]*left*right;
        }
        ans = ans%mod;
        return (int)ans;



    }
    public int [] previousSmaller(int [] arr)
    {
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        int [] pse = new int[n];

        for(int i=0;i<arr.length;i++)
        {
            while(!st.isEmpty() &&  arr[st.peek()]>= arr[i])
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
    public int []  nextSmaller(int [] arr)
    {
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        int nse [] = new int[n];

        for(int i=arr.length-1;i>=0;i--)
        {
            while(!st.isEmpty() &&  arr[st.peek()] > arr[i])
            {
                st.pop();
            }         
            if(st.isEmpty())
            {
                nse[i] = arr.length;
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
