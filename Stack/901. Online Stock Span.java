class StockSpanner {
    Stack<int[]> st = new Stack<>();
    //price , span
    public StockSpanner() {
        st = new Stack<>();
    }
    
    public int next(int price) {
        int span = 1;
        while(!st.isEmpty() && st.peek()[0] <= price){
            //add span of topmost element and remove it
            span += st.pop()[1];
            
        }
        //insert curr element
        st.push(new int[]{price,span});
        return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */
