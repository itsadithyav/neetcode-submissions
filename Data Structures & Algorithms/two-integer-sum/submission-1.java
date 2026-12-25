class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> hussMap = new HashMap<>();
        for (int i = 0; i < nums.length ; i++){
            int reqNumber = target - nums[i];
            if (hussMap.containsKey(reqNumber)){
                return new int[]{hussMap.get(reqNumber), i};
            } else {
                hussMap.put(nums[i], i);
            }
        }
        return new int[]{-1, -1};
    }
}