class Solution {
    public int[] dailyTemperatures(int[] temps) {
        int[] results = new int[temps.length];
        //keep track of indices using stack
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < temps.length; i++) {
            //while stack isnt empty and curr temp is more than temp at top of stack
            while (!stack.isEmpty() && temps[stack.peek()] < temps[i]) {
                //update result as curr index - index on top of stack
                results[stack.peek()] = i - stack.pop();
            }
            //push curr index
            stack.push(i);
        }

        return results;
    }
}
