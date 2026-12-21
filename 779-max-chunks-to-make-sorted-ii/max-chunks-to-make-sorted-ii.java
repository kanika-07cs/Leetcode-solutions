class Solution {
    public int maxChunksToSorted(int[] arr) {
        int n=arr.length;
        int[] suffix=new int[n];
        suffix[n-1]=arr[n-1];
        for(int i=n-2;i>=0;i--){
            suffix[i]=Math.min(suffix[i+1],arr[i]);
        }
        int count=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            max=Math.max(max,arr[i]);
            if(i==n-1 ||max<=suffix[i+1])
            count++;
        }
        return count;
    }
}