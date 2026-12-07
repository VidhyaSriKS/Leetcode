class Solution {
    public boolean checkGoodInteger(int n) {
        int digitSum=Sum(n);
        int squareSum=Square(n);
        return (squareSum - digitSum>=50) ? true : false;
    }
    static int Sum(int n){
        int sum=0;
        while(n>0){
            int digit=n%10;
            sum+=digit;
            n=n/10;
        }
        return sum;
    }

    static int Square(int n){
        int sum=0;
        while(n>0){
            int digit=n%10;
            sum+=digit*digit;
            n=n/10;
        }
        return sum;
    }
}