class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> r = new ArrayList<>();
        List<Integer> s = new ArrayList<>();
        Arrays.sort(nums);
        cs(0, nums, s, r);
        return r;
    }

    private void cs(int i, int[] nums, List<Integer> s, List<List<Integer>> r) {
        if (i == nums.length) {
            r.add(new ArrayList<>(s));
            return;
        }
        s.add(nums[i]);
        cs(i + 1, nums, s, r);
        s.remove(s.size() - 1);
        while (i + 1 < nums.length && nums[i] == nums[i + 1]) {
            i++;
        }
        cs(i + 1, nums, s, r);
    }
}
