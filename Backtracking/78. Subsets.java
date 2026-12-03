class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        includeExclude(nums, 0, result, new ArrayList<>());

        return result;
    }

    private void includeExclude(int[] nums, int index, List<List<Integer>> result, List<Integer> current) {
        if (index == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        // include
        current.add(nums[index]);
        includeExclude(nums, index + 1, result, current);

        // backtrack
        current.remove(current.size() - 1);

        // exclude
        includeExclude(nums, index + 1, result, current);
    }
}
