class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int slen = s.length(),plen = p.length();
        ArrayList<Integer> res = new ArrayList<>();
        if(slen<plen) return res;

        int[] sfreq = new int[26];
        int[] pfreq = new int[26];

        for(int i = 0;i < plen; i++){
            sfreq[s.charAt(i) - 'a']++;
            pfreq[p.charAt(i) - 'a']++;
        }
        if(Arrays.equals(sfreq,pfreq)) res.add(0);

        for(int i = plen;i < slen;i++){
            sfreq[s.charAt(i) - 'a']++;
            sfreq[s.charAt(i-plen) - 'a']--;

            if(Arrays.equals(sfreq,pfreq)){
                res.add(i - plen + 1);
            }
        }
        return res;
    }
}