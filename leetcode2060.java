class Solution {
    Boolean [][][]dp;
    private boolean cmb(int i,int j,String s1,String s2,int m,int n,int dif){
        if(i==m && j==n){
            return dif==0;
        }
        if(dp[i][j][dif+999]!=null){
            return dp[i][j][dif+999];
        }

        if(i<m && (s1.charAt(i)-'a')<0){
            int num=0;
            for(int k=i;k<m && k<i+3 && s1.charAt(k)-'a'<0;k++){
                num=num*10+s1.charAt(k)-'0';
               if(cmb(k+1,j,s1,s2,m,n,dif+num)){
                   return dp[i][j][dif+999]=true;
               }
            }
        }

        if(j<n &&(s2.charAt(j)-'a')<0){
            int num=0;
            for(int k=j;k<n && k<j+3 && s2.charAt(k)-'a'<0;k++){
                num=num*10+s2.charAt(k)-'0';
                if(cmb(i,k+1,s1,s2,m,n,dif-num)){
                    return dp[i][j][dif+999]=true;
                }
            }
        }
        if(dif>0 && j<n && (s2.charAt(j)-'a')>=0){
            if(cmb(i,j+1,s1,s2,m,n,dif-1)){
                return dp[i][j][dif+999]=true;
            }
        }

        if(dif<0 && i<m && (s1.charAt(i)-'a')>=0){
            if(cmb(i+1,j,s1,s2,m,n,dif+1)){
                return dp[i][j][dif+999]=true;
            }
        }
        if(dif==0 && i<m && j<n && s1.charAt(i)==s2.charAt(j)){
            if(cmb(i+1,j+1,s1,s2,m,n,dif)){
                return dp[i][j][dif+999]=true;
            }
        }
        return dp[i][j][dif+999]=false;
    }
    public boolean possiblyEquals(String s1, String s2) {
        int m=s1.length(),n=s2.length();
        dp=new Boolean[41][41][1999];
        return cmb(0,0,s1,s2,m,n,0);

        
    }
}