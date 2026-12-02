class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
        for(int ast:asteroids){
            while(!st.empty() &&st.peek()>0 && ast<0){
                if(st.peek()<-ast){
                    st.pop();
                }
                else if(st.peek()==-ast){
                    st.pop();
                    ast=0;
                    break;
                }
                else{
                    ast=0;
                    break;
                }
            }
            if(ast!=0)
            st.push(ast);
        }
        int[] ans=new int[st.size()];
        for(int i=0;i<st.size();i++){
            ans[i]=st.get(i);
        }
        return ans;
    }
}