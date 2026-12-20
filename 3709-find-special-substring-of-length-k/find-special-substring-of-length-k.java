class Solution {
    public boolean hasSpecialSubstring(String s, int k) {
        int run = 1;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                run++;
            } else {
                if (run == k) return true;
                run = 1;
            }
        }
        return run == k;
    }
}