package week1;

class leetcode28{
    public int strStr(String haystack, String needle) {
        int i = 0;
        int j = 0;
        int idx = -1;
        boolean flag = true;
        if(haystack.length() < needle.length())
        {
            return -1;
        }
        while(i < haystack.length())
        {
            if(haystack.charAt(i) != needle.charAt(j))
            {
                if(j>0)
                {
                    i = idx+1;
                }
                else
                {
                    i++;
                }
                j = 0;
                flag = true;
                idx = -1;
            }
            else
            {
                
                if(flag==true)
                {
                    idx = i;
                    flag = false;
                }
                j++;
                i++;
                if(j==needle.length())
                {
                    return idx;
                }

            }
            
        }
        return -1;
    }
}