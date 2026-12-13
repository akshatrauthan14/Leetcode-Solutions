class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        //for every odd index, replace digit w letter before it shifted by that digit itself
        for(int i = 1; i<arr.length; i+=2){
            arr[i] = (char)(arr[i] + arr[i-1] - '0');
        }
        return new String(arr);
    }
}
