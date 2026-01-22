package week1;

class leetcode4 {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;

        int [] merge = new int[n+m];
        int i=0;
        int j = 0;
        int idx = 0;
        while(i<nums1.length && j<nums2.length)
        {
            if(nums1[i]<=nums2[j])
            {
                merge[idx] = nums1[i]; 
                i++;
                idx++;
            }
            else
            {
                merge[idx] = nums2[j];
                j++;
                idx++;
            }
        }   
        while(i<nums1.length)
        {
            merge[idx] = nums1[i];
            i++;
            idx++;
        }   
        while(j<nums2.length)
        {
            merge[idx] = nums2[j];
            idx++;
            j++;
        }  
        int low = 0;
        int high = merge.length-1;

        if(merge.length%2==0)
        {
            int mid1 = (high + 1)/2;
            int mid2 = (high  - 1)/2;
            int m1 = merge[mid1];
            int m2 = merge[mid2];

            return (m1+m2)/2.0;

        }
        else
        {
            int mid = high/2;
            return merge[mid];
        }
        
    }
}
