class Solution {
    public int minimumBuckets(String hamsters) {
        int ans=0,i=0,n=hamsters.length();
        while(i<n){
            char ch=hamsters.charAt(i);
            if(ch=='H'){
                if(i+1<n && hamsters.charAt(i+1)=='.'){
                    ans++;
                    i+=3;
                }
                else if(i>0 && hamsters.charAt(i-1)=='.'){
                    ans++;
                    i++;
                }
                else{
                    return -1;
                }
            }
            else{
                i++;
            }
        }
          return ans;
        
    }
}