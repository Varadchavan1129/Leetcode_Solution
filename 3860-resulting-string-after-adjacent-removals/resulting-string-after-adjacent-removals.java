class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder ans = new StringBuilder();

        for(char ch : s.toCharArray()){

            if(!st.isEmpty()) {

                char top = st.peek();

                if(Math.abs(top-ch)==1 || Math.abs(top-ch)==25){
                    st.pop();
                    continue;
                }
            }
            st.push(ch);
        }

        while(!st.isEmpty()){
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }
}