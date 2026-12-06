class Solution {
    public int findSpecialInteger(int[] arr) {
        int n = arr.length;
        int quarter = n / 4;
        //loop till n - quarter - 1 so that atleast a qurter elements  are present 
        for (int i = 0; i < n - quarter; i++) {
            //check if curr elemtn is same as the elemtent 2 steps ahead
            if (arr[i] == arr[i + quarter]) {
                return arr[i];
            }
        }

        return -1;
    }
}
