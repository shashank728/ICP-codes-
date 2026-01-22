package week1;
import java.util.Arrays;

class Solution {
    public int firstMissingPositive(int[] arr) {
        int val = 1;
        Arrays.sort(arr);
        int n =arr.length;
        for(int i=0;i<n;i++)
        {
            

            if(arr[i]==val)
            {
                val++;
            }
            else if(arr[i]>val)
            {
                return val;
            }

        }

        return val;
    }
}
