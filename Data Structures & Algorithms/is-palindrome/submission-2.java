class Solution {
    public boolean isPalindrome(String s) {
        int start = 0, end = s.length() - 1;

        while (start < end) {
            while (start < end && !isLetterOrDigit(s.charAt(start))) start++;
            while (start < end && !isLetterOrDigit(s.charAt(end))) end--;

            if (Character.toLowerCase(s.charAt(start)) != Character.toLowerCase(s.charAt(end)))
                return false;
            else {
                start++;
                end--;
            }
        }
        return true;
    }

    public boolean isLetterOrDigit(char s) {
        return (s >= 'A' && s <= 'Z' || s >= 'a' && s <= 'z' || s >= '0' && s <= '9');
    }
}
