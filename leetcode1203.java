class Solution {
    private List<Integer>topoSort(Map<Integer,List<Integer>>mp){
        int n=mp.size();
        int []in=new int[n];
        for(int i=0;i<n;i++){
            for(int j:mp.get(i)){
                in[j]++;
            }
        }
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(in[i]==0){
                q.offer(i);
            }
        }
        List<Integer>ans=new ArrayList<>();
        while(!q.isEmpty()){
            int k=q.poll();
            ans.add(k);
            for(int ng:mp.get(k)){
                in[ng]--;
                if(in[ng]==0){
                    q.offer(ng);
                }
            }
        }
        return ans.size()==mp.size()?ans:new ArrayList<>();
    }
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for(int i=0;i<n;i++){
            if(group[i]==-1){
                group[i]=m++;
            }
        }
        Map<Integer,List<Integer>>item=new HashMap<>();
        Map<Integer,List<Integer>>gMap=new HashMap<>();
        for(int i=0;i<n;i++){
            item.put(i,new ArrayList<>());
        }
        for(int i=0;i<m;i++){
            gMap.put(i,new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            for(int j:beforeItems.get(i)){
                item.get(j).add(i);
                if(group[j]!=group[i]){
                    gMap.get(group[j]).add(group[i]);
                }
            }
        }
        List<Integer>l1=topoSort(item);
        List<Integer>l2=topoSort(gMap);
        if(l1.size()==0 ||l2.size()==0){
            return new int[]{};
        }
        Map<Integer,List<Integer>>gToItem=new HashMap<>();
        for(int it:l1){
            int g=group[it];
            gToItem.putIfAbsent(g,new ArrayList());
            gToItem.get(g).add(it);
        }
        int []ans=new int[n];
        int i=0;
        for(int g:l2){
            if(gToItem.containsKey(g)){
                for(int k:gToItem.get(g)){
                    ans[i++]=k;
                }
            }
        }
        return ans;
    }
}