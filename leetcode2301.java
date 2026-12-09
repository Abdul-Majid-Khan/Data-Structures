class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m=s.length(),n=sub.length();
        boolean [][]seen=new boolean[128][128];
        for(char[] ch:mappings){
            seen[ch[0]][ch[1]]=true;
        }
        for(int i=0;i<=m-n;i++){
              boolean ans=true;
            for(int j=0;j<n;j++){
                char ch1=s.charAt(i+j);
                char ch2=sub.charAt(j);
               if(ch1!=ch2 && !seen[ch2][ch1]){
                   ans=false;
                   break;
               }
            }
            if(ans){
                return true;
            }
        }
        return false;
        
    }
}