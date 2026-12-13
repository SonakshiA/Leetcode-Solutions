class Solution {
    private char shift(char c, int x) {
        int new_ch_num = (c - 'a' + x) % 26 + 'a';
        return (char) new_ch_num;
    }
    public String shiftingLetters(String s, int[] shifts) {
        StringBuilder sb = new StringBuilder();
        int n = shifts.length;
        int[] new_shifts = new int[n];
        
        new_shifts[n - 1] = shifts[n - 1]%26;

        for(int i=n-2;i>=0;i--){
            new_shifts[i] = (shifts[i] + new_shifts[i+1]) % 26;
        }
       
        for(int i=0;i<s.length();i++){
            sb.append(shift(s.charAt(i),new_shifts[i]));
        }
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna