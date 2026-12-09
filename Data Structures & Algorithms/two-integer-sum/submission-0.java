class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> count = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];

            if(count.containsKey(nums[i]) && nums[i] + nums[i] == target) {
                return new int[]{count.get(nums[i]), i};
            } else if(count.containsKey(diff)) {
                return new int[]{count.get(diff), i};
            }
            count.put(nums[i], i);
        }

        return new int[] {0, 0};
    }
}
