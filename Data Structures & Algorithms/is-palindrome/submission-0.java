class Solution {
    public boolean isPalindrome(String s) {
        int bottom = 0;
        int top = s.length() - 1;
        while (bottom < top) {
            char topChar = s.charAt(bottom);
            char endChar = s.charAt(top);
            if (!Character.isLetterOrDigit(topChar)) {
                bottom++;
            } else if (!Character.isLetterOrDigit(endChar)) {
                top--;
            } else {
                if (Character.toLowerCase(topChar) != Character.toLowerCase(endChar)) {
                    return false;
                }
                bottom++;
                top--;
            }
        }
        return true;
    }
}
