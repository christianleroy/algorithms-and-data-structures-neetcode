class Solution {
    public int search(int[] nums, int target) {
        return bst(0, nums.length-1, target, nums);
    }

    public int bst(int start, int end, int target, int[] nums) {
        if(start == end) {
            return nums[start] == target ? start : -1;
        }

        int mid = (start + end) / 2;

        if(target == nums[mid]) {
            return mid;
        } else if (target < nums[mid]) {
            return bst(start, mid, target, nums);
        } else {
            return bst(mid + 1, end, target, nums);
        }
    }
}
