class Solution {
    int []parent;
    int []rank;
    private void union(int u,int v){
        int pu=find(u);
        int pv=find(v);
        if(pu==pv){
            return ;
        }
        else if(rank[pu]>rank[pv]){
            parent[pv]=pu;
        }
        else if(rank[pu]<rank[pv]){
            parent[pu]=pv;
        }
        else{
            parent[pv]=pu;
            rank[pu]++;
        }
        
    }
    private int find(int u){
        if(u!=parent[u]){
            return parent[u]=find(parent[u]);
        }
        return parent[u];
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent=new int[n];
        rank=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
            rank[i]=1;
        }
        int m=requests.length;
        boolean []ans=new boolean[m];
        int i=0;

        for(int []req:requests){
            int u=req[0];
            int v=req[1];
            int pu=find(u),pv=find(v);
            boolean can=true;
            for(int []res:restrictions){
                int x=res[0],y=res[1];
                int px=find(x),py=find(y);
                if(px==pu && py==pv || px==pv && py==pu){
                    can=false;
                    break;
                }
            }
              if(can){
                ans[i++]=true;
                union(u,v);
              }
              else{
                ans[i++]=false;
              }
        }
          return ans;
        
    }
}