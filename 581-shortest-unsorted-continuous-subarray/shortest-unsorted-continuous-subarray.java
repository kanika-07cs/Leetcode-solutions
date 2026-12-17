class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n=nums.length;
        int[] sorted=new int[n];
        for (int i = 0; i < n; i++) {
            sorted[i] = nums[i];
        }
        Arrays.sort(sorted);
        int left = 0;
        int right = n - 1;
        while(left < n && nums[left] == sorted[left]){
            left++;
        }
        while(right >= 0 && nums[right] == sorted[right]){
            right--;
        }
        if(left >= right)
        return 0;
        else
        return(right - left + 1);

    }
}