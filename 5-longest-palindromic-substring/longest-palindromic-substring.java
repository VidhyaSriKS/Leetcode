class Solution {
    public String longestPalindrome(String s) {
        String max="";
        if(s.length()<=1) return s;
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                if(isPalindrome(s, i, j)){
                    String cur=s.substring(i, j+1);
                    if(cur.length()>max.length()){
                        max=cur;
                    }
                }
            }
        }
        return max;
    }
    private static boolean isPalindrome(String s,int l,int r){
        while(l<r){
            if(s.charAt(l)!=s.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}