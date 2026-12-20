class Solution {
    private int[] nse(int []arr){
        int n=arr.length;
        int []ans=new int[n];
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty()&& arr[st.peek()]>=arr[i]){
                st.pop();
            }
            ans[i]=st.isEmpty()?n:st.peek();
            st.push(i);
        }
        return ans;
    }
    private int [] pse(int []arr){
        int n=arr.length;
        int [] ans=new int [n];
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
            ans[i]=st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        return ans;
    }
    private int[] pge(int[] arr){
        int n=arr.length;
        int []ans=new int[n];
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]<arr[i]){
                st.pop();
            }
            ans[i]=st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        return ans;
    }
    private int[] nge(int[] arr){
        int n=arr.length;
        int []ans=new int[n];
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]<=arr[i]){
                st.pop();
            }
            ans[i]=st.isEmpty()?n:st.peek();
            st.push(i);
        }
        return ans;
    }
    
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        int []ps=pse(nums);
        int []ns=nse(nums);
        int []pg=pge(nums);
        int []ng=nge(nums);
        long ans1=0,ans2=0;
        for(int i=0;i<n;i++){
            int l1=i-ps[i],r1=ns[i]-i,l2=i-pg[i],r2=ng[i]-i;
            ans1+=1L*l1*r1*nums[i];
            ans2+=1L*l2*r2*nums[i];
        }
        return (ans2-ans1);
        
    }
}