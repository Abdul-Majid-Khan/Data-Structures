class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length,ans=3,len=2;
        for(int i=2;i<n;i++){
            if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2]){
                len++;
            }
            else{
                ans=Math.max(ans,Math.min(len+1,n));
                len=2;
            }
        }
        ans=Math.max(ans,Math.min(len+1,n));
        for(int i=1;i+1<n;i++){
            int d=nums[i+1]-nums[i-1];
            if(d%2!=0){
                continue;
            }
            d/=2;
            if(nums[i-1]+d==nums[i]){
                continue;
            }
            int l=1,r=1;
            for(int j=i-1;j>0 && nums[j]-nums[j-1]==d;j--){
                l++;
            }
            for(int j=i+1;j+1<n && nums[j+1]-nums[j]==d;j++){
                r++;
            }
            ans=Math.max(ans,r+l+1);
        }
          return ans;

        
    }
}