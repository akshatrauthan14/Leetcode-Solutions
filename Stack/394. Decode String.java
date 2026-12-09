class Solution {
    public String decodeString(String s) {
        Stack<Integer> cnt = new Stack<>();
        Stack<StringBuilder> str = new Stack<>();
        int num = 0;
        StringBuilder curr = new StringBuilder();
        for(char ch: s.toCharArray()){
            //case 1 - num
            if(Character.isDigit(ch)){
                num = num*10 + (ch-'0');
            } else if(ch == '['){
                //open bracket so push prev ans and reinitilaize as we will get new ans after every open bracket
                cnt.push(num);
                str.push(curr);
                num = 0;
                curr = new StringBuilder();
            } else if(ch == ']'){
                int repCnt = cnt.pop();
                StringBuilder prev = str.pop();
                //now add curr*repCnt to prev to make out string 
                for(int i = 1; i<=repCnt; i++){
                    prev.append(curr);
                }
                //modify curr for next brackets
                curr = prev;
            } else{
                //ch is a letter
                curr.append(ch);
            }
        }
        return curr.toString();
    }
}
