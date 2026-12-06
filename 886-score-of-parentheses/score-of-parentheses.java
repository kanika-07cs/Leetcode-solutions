class Solution {
    public int scoreOfParentheses(String s) {
        Stack<Integer> st=new Stack<>();
        for(char ch:s.toCharArray()){
            if(ch=='(')
            st.push(0);
            else{
                int val=st.pop();
                if(val==0)
                val=1;
                else 
                val=2*val;
                if(!st.isEmpty()){
                    int sum=st.pop();
                    st.push(sum+val);
                }
                else{
                    st.push(val);
                }
            }
        }
        return st.pop();
    }
}