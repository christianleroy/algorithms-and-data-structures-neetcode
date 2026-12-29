class Solution {
    public boolean isPalindrome(int x) {
        int copy = x;
        int res = 0;
        while(copy > 0) {
            int rem = copy % 10;
            copy = copy / 10;
            res = res * 10 + rem;
        }
        return res == x;
    }
}