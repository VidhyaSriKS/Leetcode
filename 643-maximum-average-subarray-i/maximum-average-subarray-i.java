class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        long sum=0;

        for(int i=0;i<k;i++){
            sum+=nums[i];
        }

        long res=sum;
        for(int i=k;i<n;i++){
            sum+=nums[i]-nums[i-k];
            res=Math.max(sum,res);
        }
        return (double)res/k;
    }
}