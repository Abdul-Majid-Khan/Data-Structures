class Solution {
    public int longestSubarray(int[] nums) {
        int ans=1,n=nums.length,l=0,p=0;
        while(l<n){
         int r=l;
         while(r+1<n && nums[r]<=nums[r+1]){
            r++;
         }
         int len=r-l+1;
         ans=Math.max(ans,Math.min(len+1,n));
         if(l>=2){
            boolean cl=nums[l-2]<=nums[l];
            boolean cr=(l+1<n) && nums[l-1]<=nums[l+1];
            if(cl || cr){
                ans=Math.max(ans,p+len);
            }
         }
         p=len;
         l=r+1;

        }
          return ans;
        
    }
}