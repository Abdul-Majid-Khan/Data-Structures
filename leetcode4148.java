class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int n=word.length(),m=chars.length(),ans=0;
        int []f=new int[26];
        for(int i=0;i<n;i++){
            f[word.charAt(i)-'a']++;
        }
        for(int i=0;i<m;i++){
            char ch =chars.charAt(i);
            if(f[ch-'a']!=-1){
                ans+=Math.min(limits[i],f[ch-'a']);
                f[ch-'a']=-1;
            }
        }
          return ans;
        
    }
}