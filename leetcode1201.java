class Solution {
    private long gcd(long a,long b){
        while(b!=0){
            long t=b;
            b=a%b;
            a=t;
        }
        return a;
    }
    private long lcm(long a,long b){
        long k=1L*a*b/gcd(a,b);
        return k;
    }
    private long count(long m,long a,long b,long c){
        long ans=(m/a)+(m/b)+(m/c)
                -(m/lcm(a,b))
                -(m/lcm(b,c))
                -(m/lcm(c,a))
                +(m/lcm(lcm(a,b),c));
        return ans;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long l=1,r=2*((long)1e9);
        while(l<=r){
            long m=l+(r-l)/2;
            long k=count(m,a,b,c);
            if(k>=n){
                r=m-1;
            }
            else{
                l=m+1;
            }
        }
        return (int)l;
    }
}