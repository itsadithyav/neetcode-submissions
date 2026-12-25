class Solution {
    public boolean isValid(String s) {
        if (s.length() % 2 != 0)
            return false;

        Deque<Character> parentheses = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char sChar = s.charAt(i);
            if (sChar == '(')
                parentheses.push(')');
            else if (sChar == '{')
                parentheses.push('}');
            else if (sChar == '[')
                parentheses.push(']');
            else {
                if (parentheses.isEmpty() || sChar != parentheses.pop())
                    return false;
            }
        }

        return parentheses.isEmpty();
    }
}