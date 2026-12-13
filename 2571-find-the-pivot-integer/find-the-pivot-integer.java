class Solution {
    public int pivotInteger(int n) {
        int prev = 0;
        int next = 0;
        int limit = (n*(n+1))/2;
        for(int i=1;i<=n;i++){
            next=limit-prev;
            prev+=i;
            if(prev==next)return i;
            if(prev>next)break;
        }
        return -1;
    }
}