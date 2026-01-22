package week1;
import java.util.*;

class leetcode15 {
    public List<List<Integer>> threeSum(int[] arr) {
        List<List<Integer>> ll = new ArrayList<>();
        Set<List<Integer>> set = new HashSet<List<Integer>>();
        Arrays.sort(arr);

        for(int i=0;i<arr.length-1;i++)
        {
            int left = i+1;
            int right = arr.length-1;

            while(left<right)
            {
                int sum = 0;
                sum += arr[i]+arr[left]+arr[right];
                if(sum==0)
                {
                    set.add(Arrays.asList(arr[i],arr[left],arr[right]));

                    left++;
                    right--;
                }
                else if(sum<0)
                {
                    left++;
                }
                else
                {
                    right--;
                }

            }

        }
        ll.addAll(set);
        return ll;


    }
}
