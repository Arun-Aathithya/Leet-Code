class Solution {
    public double myPow(double x, long n) {
        if(n<0) return 1.0 / pow(x,-n);
        return pow(x,n);
    }
    private double pow(double x, long n){
        if(n==0) return 1.0;
        double half = pow(x,n/2);
        return n%2==0 ? half*half : half*half*x;
    }
}