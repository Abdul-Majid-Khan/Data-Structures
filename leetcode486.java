class Solution {
    private int cmb(int []nums,int i,int j,int[][]dp){
        if(i==j){
            return nums[i];
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int l=nums[i]-cmb(nums,i+1,j,dp);
        int r=nums[j]-cmb(nums,i,j-1,dp);
        return dp[i][j]=Math.max(l,r);
    }
    public boolean predictTheWinner(int[] nums) {
          int n=nums.length;
          if(n%2==0){
            return true;
          }
          int[][]dp=new int[n][n];
          for(int []r:dp){
            Arrays.fill(r,-1);
          }
          return cmb(nums,0,n-1,dp)>=0;
        
    }
}