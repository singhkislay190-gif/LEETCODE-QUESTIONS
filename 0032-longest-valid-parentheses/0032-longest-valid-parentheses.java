
import java.util.*;

class Solution {
    public int longestValidParentheses(String s) {

        Stack<Integer> st = new Stack<>();

        // Initially push -1
        st.push(-1);

        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {

            // If opening bracket
            if (s.charAt(i) == '(') {
                st.push(i);
            }

            // If closing bracket
            else {

                st.pop();

                // If stack becomes empty
                if (st.isEmpty()) {
                    st.push(i);
                }

                // Calculate valid length
                else {
                    maxLen = Math.max(maxLen, i - st.peek());
                }
            }
        }

        return maxLen;
    }
}
