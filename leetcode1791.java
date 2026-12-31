class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length+1;
        int []out=new int[n];
        for(int []ed:edges){
            out[ed[0]-1]++;
            out[ed[1]-1]++;
        }
        for(int i=0;i<n;i++){
            if(out[i]==n-1){
                return i+1;
            }
        }
         return -1;
        
    }
}