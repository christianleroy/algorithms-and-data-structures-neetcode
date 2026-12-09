class Solution {
    public boolean isPalindrome(String palindrome) {
        boolean isPalindrome = true;
        int i = 0, j = palindrome.length() - 1;
        while(i < j) {
            if(isAlphaNum(palindrome.charAt(i)) && isAlphaNum(palindrome.charAt(j))) {
                if(convert(palindrome.charAt(i++)) != convert(palindrome.charAt(j--))) {
                    isPalindrome = false;
                    break;
                }
            } else {
                if(!isAlphaNum(palindrome.charAt(i))) {
                    i++;
                }
                if(!isAlphaNum(palindrome.charAt(j))) {
                    j--;
                }
            }
        }
        return isPalindrome;

    }

    private static boolean isAlphaNum(char c) {
        return (c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
    }

    private static char convert(char c) {
        if (c >= 'A' && c <= 'Z') {
            c += 32;
        }
        return c;
    }
}
