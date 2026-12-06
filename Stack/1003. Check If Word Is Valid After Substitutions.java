class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(char ch: s.toCharArray()){
            if(ch == 'a' || ch == 'b'){
                st.push(ch);
            } else{
                //ch is c
                //check top 2 elements of stack
                if(st.size()<2){
                    return false;
                }
                //first top should be b
                if(st.peek() != 'b'){
                    return false;
                }
                st.pop();
                //2nd top should be a
                if(st.peek() != 'a'){
                    return false;
                }
                st.pop();
            }
        }
        return st.isEmpty();
    }
}
