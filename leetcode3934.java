class Solution {
    int mod=(int)1e9+7;
    long[]pow;
    private boolean check(int[]nums,int m,int b){
        Map<Long,Integer>mp=new HashMap<>();
       long hash=0;
       int i=0,j=0,n=nums.length;
       while(j<n){
        hash=(hash*b+nums[j])%mod;
        if(j-i+1<m){
            j++;
        }
        else{
            mp.merge(hash,1,Integer::sum);
            int s=j-i+1;
            hash=(hash-((nums[i]*pow[s-1])%mod)+mod)%mod;
            i++;
            j++;
        }
       }
       boolean ans=mp.values().stream().anyMatch(v->v.equals(1));
       return ans;
    }
    public int smallestUniqueSubarray(int[] nums) {
        int max=Arrays.stream(nums).max().getAsInt();
        int b=max+1,n=nums.length;
        pow=new long[n+1];
        pow[0]=1;
        for(int i=1;i<n+1;i++){
            pow[i]=1L*(pow[i-1]*b)%mod;
        }
        int l=1,r=n-1,ans=n;
        while(l<=r){
            int m=l+(r-l)/2;
            if(check(nums,m,b)){
                ans=m;
                r=m-1;
            }
            else{
                l=m+1;
            }
        } 
          return ans;


        
    }
}