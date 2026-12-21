
impport java.util.*;
class Solution {
    public int countSubarrays(int[] nums) {
        int n=nums.length,ans=0;
        Map<Integer,Integer>mp=new HashMap<>();
        for(int i:nums){
            mp.merge(i,1,Integer::sum);
            if(mp.get(i)==2){
                ans++;
                mp.put(i,1);
            }
        }
         return ans;
        
    }
}