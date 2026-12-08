class Solution {
    public int sortArray(int[] nums, int[] pre, int[] cost) {
        int n=nums.length;
        char [] ex=new char[n];
        char[] pat=new char[n];
        for(int i=0;i<n;i++){
            ex[i]=(char)nums[i];
            pat[i]=(char)i;
        }
        String s1=new String(ex);
        String s2=new String(pat);
        Map<String,Integer>dist=new HashMap<>();
        dist.put(s1,0);
        PriorityQueue<Map.Entry<Integer,String>>pq=new PriorityQueue<>(
            (x,y)->Integer.compare(x.getKey(),y.getKey()));
        pq.offer(Map.entry(0,s1));
        while(!pq.isEmpty()){
            var mp=pq.poll();
            int k=mp.getKey();
            String v=mp.getValue();
            if(v.equals(s2)){
                return k;
            }
            if(k>dist.get(v)){
                continue;
            }
            for(int i=0;i<pre.length;i++){
                int l=pre[i],c=cost[i];
                StringBuilder sb=new StringBuilder(v.substring(0,l)).reverse().append(v.substring(l));
                String s=sb.toString();
                if(k+c<dist.getOrDefault(s,Integer.MAX_VALUE)){
                    dist.put(s,k+c);
                    pq.offer(Map.entry(k+c,s));
                }
            }
        }    

        return -1;
    }
}