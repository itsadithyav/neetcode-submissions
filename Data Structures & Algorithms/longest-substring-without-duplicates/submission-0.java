class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0, maxSize = 0;
        Map<Character, Integer> map = new HashMap<>();
        for (int r = 0; r < s.length(); r++) {
            char a = s.charAt(r);
            if (map.containsKey(a)) {
                l = Math.max(l, map.get(a) + 1);
            }
            map.put(a, r);
            maxSize = Math.max(maxSize, r - l + 1);
        }
        return maxSize;
    }
}
