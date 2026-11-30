class Solution {
    public int poorPigs(int buckets, int minutesToDie, int minutesToTest) {
        int k=(minutesToTest/minutesToDie)+1,x=k;
        if(buckets==1){
            return 0;
        }
        if(buckets<=k){
            return 1;
        }
        int ans=1;
        while(buckets>k){
            ans++;
            k*=x;
        }
         return ans;

        
    }
}