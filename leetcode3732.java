class Solution {
    public long maxProduct(int[] nums) {
        int m1=Integer.MIN_VALUE,m2=m1,n=nums.length,k=100000;
        for(int i=0;i<n;i++){
            if(Math.abs(nums[i])>m1){
                m2=m1;
                m1=Math.abs(nums[i]);
            }
            else if(Math.abs(nums[i])>m2){
                m2=Math.abs(nums[i]);
            }
        }
        return 1L*k*m1*m2;
    }
}