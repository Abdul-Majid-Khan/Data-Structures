class Solution {
    int[]parent;
    int []rank;
    private int find(int a){
        if(parent[a]!=a){
            parent[a]=find(parent[a]);
        }
          return parent[a];
    }
    private void union(int a,int b){
        int pa=find(a);
        int pb=find(b);
        if(pa==pb){
            return;
        }
        if(rank[pa]>rank[pb]){
            parent[pb]=pa;
        }
        else if(rank[pa]<rank[pb]){
            parent[pa]=pb;
        }
        else{
            parent[pb]=pa;
            rank[pa]++;
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        parent=new int[n];
        rank=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
            rank[i]=1;
        }
        for(List<Integer>l:pairs){
            int a=l.get(0),b=l.get(1);
            union(a,b);
        }
        Map<Integer,List<Integer>>mp=new HashMap<>();
        for(int i=0;i<n;i++){
            int pi=find(i);
            mp.computeIfAbsent(pi,k->new ArrayList<>()).add(i);
        }
         char []ch=new char[n];
        for(int k:mp.keySet()){
            List<Integer>l=new ArrayList<>(mp.get(k));
               Collections.sort(l,
               (a,b)->Integer.compare(s.charAt(a),s.charAt(b)));
               for(int i=0;i<l.size();i++){
                int idx=mp.get(k).get(i);
                int sm=l.get(i);
                ch[idx]=s.charAt(sm);
               }
        }
        String ans=new String(ch);
         return ans;
    }
}