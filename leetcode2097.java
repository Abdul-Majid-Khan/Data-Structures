//Eulerian Path(Hierholzer's Algorithm)
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n=pairs.length;
        Map<Integer,List<Integer>>adj=new HashMap<>();
        Map<Integer,Integer>deg=new HashMap<>();
        for(int []p:pairs){
            int u=p[0],v=p[1];
            adj.computeIfAbsent(u,k->new ArrayList()).add(v);
            deg.merge(u,1,Integer::sum);
            deg.merge(v,-1,Integer::sum);
        }
        int start=pairs[0][0];
        for(int k:deg.keySet()){
            int v=deg.get(k);
            if(v==1){
                start=k;
                break;
            }
        }
        int []order=new int[n+1];
        Deque<Integer>st=new ArrayDeque<>();
        int idx=n;
        st.push(start);
        while(!st.isEmpty()){
            int u=st.peek();
            List<Integer>l=adj.get(u);
            if(l!=null && l.size()!=0){
                st.push(l.remove(l.size()-1));
            }
            else{
                order[idx--]=st.pop();
            }
        }
        int [][]ans=new int[n][2];
        for(int i=0;i<n;i++){
            ans[i][0]=order[i];
            ans[i][1]=order[i+1];
        }
         return ans;



        
    }
}