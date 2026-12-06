class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int m=grid.length,n=grid[0].length;
        int [][]dir={{-1,0},{0,1},{1,0},{0,-1}};
        int []bits={1,2,4,8};
        Queue<int[]>q=new ArrayDeque<>();
        boolean[][]seen=new boolean[m][n];
        for(int i=0;i<m;i++){
          for(int j=0;j<n;j++){
            int u=grid[i][j]&1;
            int r=grid[i][j]&2;
            int d=grid[i][j]&4;
            int l=grid[i][j]&8;
            if(i==0 && u!=0 || i==m-1 && d!=0 || j==0 && l!=0 || j==n-1 && r!=0 ){
                q.offer(new int[]{i,j,1});
                seen[i][j]=true;
            }
          }
        }
        int tx=target[0],ty=target[1];
        while(!q.isEmpty()){
            int []r=q.poll();
            int x=r[0],y=r[1],c=r[2];
            if(x==tx && y==ty){
                return c;
            }
            for(int i=0;i<4;i++){
                int b=grid[x][y]& bits[i];
                if(b!=0){
                int nx=x+dir[i][0];
                int ny=y+dir[i][1];
              if(nx>=0 && nx<m && ny>=0 && ny<n && !seen[nx][ny]){
                q.offer(new int[]{nx,ny,c+1});
                seen[nx][ny]=true;
              }
                }
            }
        }
           return -1;
        
    }
}