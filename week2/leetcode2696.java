package week2;
import java.util.Stack;
class leetcode2696 {
    public int minLength(String s) {
        String ans = "";
        int size = s.length();
        Stack<Character> st = new Stack<>();

        for(int i=0;i<s.length();i++)
        {
            if(!st.isEmpty() && st.peek()== 'A' && s.charAt(i)=='B' )
            {
                st.pop();
            }
            else if(!st.isEmpty() && st.peek() == 'C' && s.charAt(i)=='D')
            {
                st.pop();
            }
            else
            {
                st.push(s.charAt(i));

            }
        }

        return st.size();

    }
}
