// class Solution {
//     public int longestSubarray(int[] nums) {
//         int n = nums.length;
//         int[] left = new int[n], right = new int[n];  // the non-decreasing run that ends at i, that starts at i
//         Arrays.fill(left, 1);
//         Arrays.fill(right, 1);
//         for (int i = 1; i < n; i++)
//             if (nums[i - 1] <= nums[i])
//                 left[i] = left[i - 1] + 1;
//         for (int i = n - 2; i >= 0; i--)
//             if (nums[i] <= nums[i + 1])
//                 right[i] = right[i + 1] + 1;


//         int ans = Math.min(Arrays.stream(left).max().getAsInt() + 1, n);  // a whole run and one replaced neighbour
//         for (int i = 1; i < n - 1; i++)
//             if (nums[i - 1] <= nums[i + 1])  // nums[i] replaced: two runs glued together
//                 ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);

//         return ans;
//     }
// }
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 1) {
            return n;
        }
        int prevStart = -1;
        int currStart = 0;
        int maxLength = 1;
        for (int currEnd = 0; currEnd < n; currEnd++) {
            if (currEnd + 1 < n && nums[currEnd] <= nums[currEnd + 1]) {
                continue;
            }
            int currSize = currEnd - currStart + 1;
            maxLength = Math.max(maxLength, currSize);
            if (prevStart != -1) {
                int prevEnd = currStart - 1;
                int prevSize = prevEnd - prevStart + 1;
                int candidate;
                if (prevSize == 1 || currSize == 1) {
                    candidate = prevSize + currSize;
                } else {
                    int a = nums[prevEnd - 1];
                    int b = nums[prevEnd];
                    int c = nums[currStart];
                    int d = nums[currStart + 1];
                    if (c >= a || d >= b) {
                        candidate = prevSize + currSize;
                    } else {
                        candidate = Math.max(prevSize, currSize) + 1;
                    }
                }
                maxLength = Math.max(maxLength, candidate);
            }
            prevStart = currStart;
            currStart = currEnd + 1;
        }
        return maxLength;
    }
}
