class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int len = s.length();
        for(int i = 0 ; i < len ; i++) {
            if (!Character.isLetter(s.charAt(i))) {
                System.out.println(s.charAt(i));
                sb.append((char) (s.charAt(i-1) + (s.charAt(i) - '0')));
            } else {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna