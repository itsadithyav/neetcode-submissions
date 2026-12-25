class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> hussMap = new HashMap<>();
        for (int num: nums) {
            if (hussMap.get(num) != null) return true;
            else hussMap.put(num, 1);
        }
        return false;
    }
}