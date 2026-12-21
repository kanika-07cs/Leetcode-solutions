class Solution {
    public long numberOfSubarrays(int[] nums) {
        Stack<int[]> st = new Stack<>();
        long ans = 0;
        for(int x : nums){
            while(!st.isEmpty() && st.peek()[0]<x){
                st.pop();
            }
            if(!st.isEmpty() && st.peek()[0]==x){
                st.peek()[1]++;
                ans+=st.peek()[1];
            } 
            else{
                st.push(new int[]{x,1});
                ans++;
            }
        }
        return ans;
    }
}