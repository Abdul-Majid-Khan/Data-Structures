class Solution {
    Map<Integer,Integer>parent;
    Map<Integer,Integer>rank;
    private int find(int x){
        if(parent.get(x)!=x){
            parent.put(x,find(parent.get(x)));
        }
        return parent.get(x);
    } 
    private void union(int x,int y){
        int px=find(x);
        int py=find(y);
        if(px==py){
            return;
        }
        if(rank.get(px)>rank.get(py)){
            parent.put(py,px);
        }
        else if(rank.get(px)<rank.get(py)){
            parent.put(px,py);
        }
        else{
            parent.put(py,px);
            rank.put(px,rank.get(px)+1);
        }

    }
    public int minOperations(int[] nums) {
        int ans=0,n=nums.length;
        parent=new HashMap<>();
        rank=new HashMap<>();
        for(int i=0;i<n;i++){
            parent.put(nums[i],nums[i]);
            rank.put(nums[i],1);
        }
        for(int i=0;i<=n/2;i++){
            int px=find(nums[i]);
            int py=find(nums[n-i-1]);
            if(nums[i]!=nums[n-i-1] && px!=py){
                union(nums[i],nums[n-i-1]);
                ans++;
            }
        }
          return ans;
        
    }
}