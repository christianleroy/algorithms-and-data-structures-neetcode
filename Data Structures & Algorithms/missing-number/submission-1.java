class Solution {
    public int missingNumber(int[] nums) {
        int[] tab = new int[nums.length + 1];
        Arrays.fill(tab, -1);
        for(int i = 0; i < nums.length; i++) {
            tab[nums[i]] = nums[i];
        }

        for(int i = 0; i < tab.length; i++) {
            if(tab[i] == -1) {
                return i;
            }
        }

        return 0;
    }
}
