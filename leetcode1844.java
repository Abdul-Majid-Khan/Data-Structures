class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(i%2==0){
                sb.append(ch);
            }
            else{
                char ch2=(char)(sb.charAt(i-1)+s.charAt(i)-'0');
                sb.append(ch2);
            }
        }
          return sb.toString();

        
    }
}