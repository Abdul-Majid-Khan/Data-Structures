class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> mp=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            mp.put(nums[i],i);
        }
        for(int []op:operations){
            int idx=mp.get(op[0]);
            nums[idx]=op[1];
            mp.remove(op[0]);
            mp.put(op[1],idx);
            
        }
          return nums;
        
    }
}