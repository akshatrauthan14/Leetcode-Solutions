class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for(int ast: asteroids){
            if(ast >= 0){
                st.push(ast);
            } else{
                //ast < 0 means 2 cases
                //direct insert
                //check needed
                if(st.isEmpty()){
                    st.push(ast);
                } else if(!st.isEmpty() && st.peek()<0){
                    st.push(ast);
                } else{
                    // 1st +ve 2nd -ve
                    //collision
                    boolean destroyed = false; // make flag to show if ast is alive or not by collision
                    while(!st.isEmpty() && ast<0 && st.peek()>0){
                        if(st.peek() < -ast){
                            //st.peek is destroyed
                            st.pop();
                            continue; // check same ast for other top vals of stack
                        } else if( st.peek() > -ast){
                            //ast is destroyed, no insert
                            destroyed = true;
                            //no need to check other elements in stack
                            break;
                        } else {
                            //st.peek == -ast
                            //both are destroyed
                            st.pop();
                            destroyed = true;
                            break;
                        }
                    }
                    if(destroyed == false){
                        st.push(ast);
                    }
                }
                
            }
        }
        //ans is stored in stack
        int[] ans = new int[st.size()];
        for(int i = st.size()-1; i>=0; i--){
            ans[i] = st.pop();
        }
        return ans;
    }
}
