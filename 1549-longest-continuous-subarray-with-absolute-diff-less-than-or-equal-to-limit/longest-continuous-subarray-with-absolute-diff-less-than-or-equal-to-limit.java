class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> max=new ArrayDeque<>();
        Deque<Integer> min=new ArrayDeque<>();
        int left=0,ans=0,n=nums.length;
        for(int right=0;right<n;right++){
            while(!max.isEmpty() && nums[max.peekLast()]<nums[right]){
                max.pollLast();
            }
            max.offerLast(right);
            while(!min.isEmpty() && nums[min.peekLast()]>nums[right]){
                min.pollLast();
            }
            min.offerLast(right);
            while(nums[max.peekFirst()]-nums[min.peekFirst()]>limit){
                left++;
                if(!max.isEmpty()&& max.peekFirst()<left)
                max.pollFirst();
                if(!min.isEmpty()&& min.peekFirst()<left)
                min.pollFirst();
            }
            ans=Math.max(ans,right-left+1);
        }
        return ans;
    }
}