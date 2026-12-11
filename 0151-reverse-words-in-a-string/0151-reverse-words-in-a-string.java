class Solution {
    public String reverseWords(String s) {
        s = s.trim();
        StringBuilder ans = new StringBuilder();
        int st = s.length() - 1;

        for (int i = s.length() - 1; i >= 0; i--) {
            // Skip consecutive spaces
            if (s.charAt(i) == ' ') {
                if (i < st) {
                    ans.append(s.substring(i + 1, st + 1)).append(" ");
                }
                st = i - 1;
            }
        }
        ans.append(s.substring(0, st + 1));
        return ans.toString();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna