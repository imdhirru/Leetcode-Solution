class Solution {
    public double myPow(double x, int n) {
        long N = n;
        // if(N == 0) return 1.0;

        if(N < 0){
            return 1.0 / power(x, -N);
        }
        
       return power(x, N);
    }

    static double power(double x, long N){
        
        if(N == 0) return 1.0;
        double smallAns = power(x, N / 2);

        if(N % 2 == 0){
            return smallAns * smallAns;
        }

        return x * smallAns * smallAns;
    }
}