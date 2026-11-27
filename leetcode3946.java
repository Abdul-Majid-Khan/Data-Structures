class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n=items.length;
        int[][]dp=new int[n+1][budget+1];
        int []pc=new int[n];
        int mp=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            int f1=items[i][0],c=0;
            for(int j=0;j<n;j++){
               if(i!=j && items[j][0]%f1==0){
                c++;
               }
            }
            mp=Math.min(mp,items[i][1]);
            pc[i]=c;
        }
        for(int i=1;i<=n;i++){
            int p=items[i-1][1];
            for(int j=0;j<=budget;j++){
                int nt=dp[i-1][j];
                int t=0;
                if(j>=p){
                  t=1+dp[i-1][j-p]+pc[i-1];    
                }
                dp[i][j]=Math.max(nt,t);
            }
        }
        int ans=0;
        for(int i=0;i<=budget;i++){
            int extra=(budget-i)/mp;
            ans=Math.max(ans,dp[n][i]+extra);
        }
           
           return ans;
        
    }
}