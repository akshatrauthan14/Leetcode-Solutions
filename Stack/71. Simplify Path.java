class Solution {
    public String simplifyPath(String path) {
        Stack<String> st = new Stack<>();
        String[] parts = path.split("/");
        for(String part:parts){
            if(part.isEmpty()){
                //ignore
                continue;
            }
            if(part.equals(".")){
                //ignore .
                continue;
            }
            if(st.isEmpty() && part.equals("..")){
                continue;
            }
            if(!st.isEmpty() && part.equals("..")){
                //remove prev dir
                st.pop();
            } else{
                //we found a char dir
                st.push(part);
            }
        }
        if(st.isEmpty()){
            // we r at root dir
            return "/";
        } else{
            //build the ans
            StringBuilder sb = new StringBuilder();
            while(!st.isEmpty()){
                sb.insert(0, "/" + st.pop());
            }
            return sb.toString();
        }
    }
}
