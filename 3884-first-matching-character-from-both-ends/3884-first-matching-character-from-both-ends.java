class Solution {
    public int firstMatchingIndex(String s) {
        int i = 0;
        int n = s.length();
        int j = n - i - 1;
        while(i<=j){
            System.out.println(i);
            if(s.charAt(i)==s.charAt(j)) {
                System.out.println(s.charAt(i));
                return i;
            }
            i++;
            j = n - i - 1;
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna