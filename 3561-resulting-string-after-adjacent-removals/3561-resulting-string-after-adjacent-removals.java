class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder sb = new StringBuilder();
        st.push(s.charAt(0));

        for(int i = 1; i < s.length(); i++) {
            char c1 = s.charAt(i);
            if(!st.isEmpty()) {
                char c2 = st.peek();
                char adj1 = (char) ((c1-'a'+1)%26 + 'a');
                char adj2 = (char) ((c1-'a'-1 + 26) % 26 + 'a');

                if(c2 == adj1 || c2 == adj2) {
                    st.pop();
                } else {
                    st.push(c1);
                }  
            } else {
                st.push(c1);
            }
            
        }
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna