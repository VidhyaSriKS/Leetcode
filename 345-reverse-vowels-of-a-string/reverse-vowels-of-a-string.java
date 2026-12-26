class Solution {
    public String reverseVowels(String s) {
        char[] c=s.toCharArray();
        int left=0;
        int right=s.length()-1;
        while(left<right){
            if(!isVowel(c[left])) left++;
            else if(!isVowel(c[right])) right--;
            else{
                char t=c[left];
                c[left]=c[right];
                c[right]=t;
                left++;
                right--;
            }
        }
        return new String(c);
    }

    private boolean isVowel(char c){
        return c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U';
    }
}