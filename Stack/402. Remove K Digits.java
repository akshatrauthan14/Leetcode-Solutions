class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> st = new Stack<>();
        //monotonic stack
        for(char ch: num.toCharArray()){
            while(!st.isEmpty() && k >0 && st.peek()>ch){
                st.pop();
                k--;
            }
            //insert curr char
            st.push(ch);
        }
        //if some removals are pending then remove them too
        while(k>0 && !st.isEmpty()){
            st.pop();
            k--;
        }
        //build ur ans str
        StringBuilder ans = new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        ans.reverse();
        //handle leading zeroes
        int i = 0;
        while(i<ans.length() && ans.charAt(i) == '0'){
            i++;
        }
        String res = ans.substring(i);
        return res.length() == 0? "0":res;
    }
}
