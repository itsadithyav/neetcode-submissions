class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        int Left = 0;

        for (int i = 0; i < nums.length; i++) {
            if (i - Left > k) {
                set.remove(nums[Left]);
                Left++;
            }

            if (!set.add(nums[i])) {
                return true;
            }
        }
        return false;
    }
}