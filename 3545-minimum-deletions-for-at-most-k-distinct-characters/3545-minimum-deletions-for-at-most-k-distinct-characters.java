class Solution {
    public int minDeletion(String s, int k) {
        HashSet<Character> set = new HashSet<>();
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0 ; i < s.length() ; i++) {
            set.add(s.charAt(i));
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i),0)+1);
        }

        int deletions_needed = set.size() - k;
        int[] arr = new int[set.size()];

        if(deletions_needed <= 0) return 0;

        int idx = 0;
        for(char x: map.keySet()) {
            arr[idx] = map.get(x);
            idx++;
        }

        Arrays.sort(arr);
        
        int ans = 0;
        idx = 0;
        while (deletions_needed!=0){
            ans += arr[idx];
            idx+=1;
            deletions_needed-=1;
        }

        return ans;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna