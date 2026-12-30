class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer>mp=new HashMap<>();
        for(String s:arr){
          mp.merge(s,1,Integer::sum);
        }
        for(String s:arr){
            if(k==1 && mp.get(s)==1){
                return s;
            }
            else if(mp.get(s)==1) {
                mp.remove(s);
                k--;
            }
            
        }
         return "";
        
    }
}