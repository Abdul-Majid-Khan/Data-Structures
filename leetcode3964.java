class Solution {
    public int minLights(int[] lights) {
        int n=lights.length,ans=0;
        int []dif=new int [n];
        for(int i=0;i<n;i++){
            if(lights[i]==0){
                continue;
            }
            int l=Math.max(0,i-lights[i]);
            int r=Math.min(n-1,i+lights[i]);
            dif[l]+=1;
            if(r+1<n){
                dif[r+1]-=1;
            }
        }
        int cm=0;
        for(int i=0;i<n;i++){
            cm+=dif[i];
            if(cm==0){
                cm+=1;
                int r=Math.min(n-1,i+2);
                ans+=1;
                if(r+1<n){
                    dif[r+1]-=1;
                }
            }
        }
        return ans;

        
    }
}