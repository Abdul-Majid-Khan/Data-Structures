class Solution {
    public long appealSum(String s) {
        int n=s.length();
        int []lSeen=new int[26];
        Arrays.fill(lSeen,-1);
        long ans=0;
        for(int i=0;i<n;i++){
            ans+=1L*(i-lSeen[s.charAt(i)-'a'])*(n-i);
            lSeen[s.charAt(i)-'a']=i;
        }
         return ans;
        
    }
}