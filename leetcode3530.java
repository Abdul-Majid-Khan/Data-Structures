class Solution {
    List<List<Integer>> adj;
    int [] in;
    int [] dp;
    private int cmb(int n,int []score,int mask){
        if(mask==(1<<n)-1){
            return 0;
        }
        if(dp[mask]!=-1){
            return dp[mask];
        }
        int p=Integer.bitCount(mask)+1;
        int max=0;
        for(int i=0;i<n;i++){
            if(in[i]!=0 || (mask &(1<<i))!=0){
                continue;
            }
            for(int ch:adj.get(i)){
                in[ch]--;
            }
            max=Math.max(max,p*score[i]+cmb(n,score,mask|(1<<i)));
            for(int ch:adj.get(i)){
                in[ch]++;
            }
        }
        return dp[mask]=max;
    }

    public int maxProfit(int n, int[][] edges, int[] score) {
        adj=new ArrayList<>();
        in=new int[n];
        dp=new int[1<<n];
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        Arrays.fill(dp,-1);
        for(int []ed:edges){
            int u=ed[0];
            int v=ed[1];
            in[v]++;
            adj.get(u).add(v);
        }
        return cmb(n,score,0);
        
    }
}