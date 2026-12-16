class Solution {
    public long subArrayRanges(int[] nums) {
      int n=nums.length;  
      long maxSum=0,minSum=0;
      Stack<Integer> st=new Stack<>();
      for(int i=0;i<=n;i++){
        while(!st.isEmpty() && (i==n||nums[st.peek()]>nums[i])){
            int mid=st.pop();
            int left;
            if(st.isEmpty())
            left=mid+1;
            else
            left=mid-st.peek();
            int right=i-mid;
            minSum+=(long)nums[mid]*left*right;
        }
        st.push(i);
      }
      st.clear();
      for(int i=0;i<=n;i++){
        while(!st.isEmpty() && (i==n||nums[st.peek()]<nums[i])){
            int mid=st.pop();
            int left;
            if(st.isEmpty())
            left=mid+1;
            else
            left=mid-st.peek();
            int right=i-mid;
            maxSum+=(long)nums[mid]*left*right;
        }
        st.push(i);
      }
      return maxSum-minSum;
    }
}