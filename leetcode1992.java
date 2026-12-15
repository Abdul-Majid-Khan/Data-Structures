import java.util.*;
class Solution {
    List<int[]>list=new ArrayList<>();
    private void bfs(int [][]land,boolean[][]seen,int minX,int minY,int maxX,int maxY){
       int m=land.length,n=land[0].length;
       int [][]dir={{1,0},{0,1},{-1,0},{0,-1}};
       Queue<int[]>q=new ArrayDeque<>();
       q.offer(new int[]{minX,minY});
       seen[minX][minY]=true;
       while(!q.isEmpty()){
        int []r=q.poll();
        int x=r[0],y=r[1];
        for(int []d:dir){
            int nx=x+d[0];
            int ny=y+d[1];
            if(nx>=0 && nx<m && ny>=0 && ny<n && land[nx][ny]==1 &&        !seen[nx][ny]){
                maxX=Math.max(nx,maxX);
                maxY=Math.max(ny,maxY);
                seen[nx][ny]=true;
                q.offer(new int[]{nx,ny});
            }
        }
       }
       list.add(new int[]{minX,minY,maxX,maxY});
    }
    public int[][] findFarmland(int[][] land) {
        int c=0,m=land.length,n=land[0].length;
        boolean[][]seen=new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1 && !seen[i][j]){
                    bfs(land,seen,i,j,i,j);
                }
            }
        }
        int [][]ans=new int[list.size()][4];
        for(int i=0;i<list.size();i++){
            ans[i]=list.get(i);
        }
          return ans;
        
    }
}