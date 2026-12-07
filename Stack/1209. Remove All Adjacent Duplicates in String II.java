class Solution {
    public String removeDuplicates(String s, int k) {
        //use only 1 stack
        Stack<int []> st = new Stack<>();
        //arr consists of letter and its freq count
        for(char ch: s.toCharArray()){
            if(!st.isEmpty() && st.peek()[0] == ch){
                //inc freq count if same letter found
                st.peek()[1]++;
            } else{
                //if new letter found, push the letter and its frq in stack
                st.push(new int[] {ch,1});
            }
            //if the freq == k then remove the element
            if(st.peek()[1] == k){
                st.pop();
            }
        }
        //use sb to make ans
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            int top[] = st.pop();
            while(top[1] > 0){
                sb.append((char)top[0]);
                top[1]--;
            } 
        }
        return sb.reverse().toString();
    }
}
