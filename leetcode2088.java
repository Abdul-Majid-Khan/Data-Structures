class Solution {
    private int count(int [][]grid){
        int c=0,m=grid.length,n=grid[0].length,x=0;
        int [][]dp=new int[m][n];
        for(int []i:grid){
            dp[x++]=i.clone();
        }
        for(int i=1;i<m;i++){
            for(int j=1;j<n-1;j++){
                if(grid[i][j]==1 && grid[i-1][j]>0){
                    dp[i][j]=Math.min(dp[i-1][j-1],dp[i-1][j+1])+1;
                    c+=dp[i][j]-1;
                }
            }
        }
        return c;
    }
    public int countPyramids(int[][] grid) {
        int m=grid.length,n=grid[0].length,y=m-1;
        int ans=count(grid);
        int [][]arr=new int [m][n];
        for(int []i:grid){
            arr[y--]=i.clone();
        }
        ans+=count(arr);
        return ans;
        
        
    }
}