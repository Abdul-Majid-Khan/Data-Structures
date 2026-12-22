class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length(),ans=0;
        int []f=new int[26];
        for(int i=0;i<n;i++){
           f[s.charAt(i)-'a']++;
        }
        Arrays.sort(f);
        for(int i=0;i<26-k;i++){
            ans+=f[i];
        }
          return ans;
        
    }
}