class Solution {
    public int countGoodSubstrings(String s) {
        char[] c=s.toCharArray();
        int n=c.length;
        int count=0;
        
        for(int i=0;i<=n-3;i++){
            Set<Character> set=new HashSet<>();
            for(int j=i;j<i+3;j++){
                set.add(c[j]);
                if(set.size()==3){
                    count++;
                }
            }
        }
        return count;
    }
}