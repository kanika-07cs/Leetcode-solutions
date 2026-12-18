class Solution {
    public int maximalRectangle(char[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int[] height=new int[n];
        int max=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]=='1')
                height[j]++;
                else
                height[j]=0;
            }
            max=Math.max(max,largest(height));
        }
        return max;
    }
    public int largest(int[] height){
        int n=height.length,max=0;
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<=n;i++){
            int curr;
            if(i==n)
            curr=0;
            else 
            curr=height[i];
            while(!st.isEmpty()&&height[st.peek()]>curr){
                int h=height[st.pop()];
                int width;
                if(st.isEmpty())
                width=i;
                else
                width=i-st.peek()-1;
                int area=width*h;
                max=Math.max(max,area);
            }
            if(i<n)
            st.push(i);
        }
        return max;
    }
}