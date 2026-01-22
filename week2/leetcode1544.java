package week2;
import java.util.Stack;
class leetcode1544 {
    public String makeGood(String s) {
        String ans = "";
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            if(!st.isEmpty() && Math.abs(s.charAt(i) - st.peek()) == 32)
            {
                st.pop();
            }
            else
            {
                st.push(s.charAt(i));
            }

        }
        while(!st.isEmpty())
        {
            ans = st.pop() + ans;
        }

        return ans;
    }
}
