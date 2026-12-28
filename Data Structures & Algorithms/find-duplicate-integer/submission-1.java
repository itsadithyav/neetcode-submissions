class Solution {
    public int findDuplicate(int[] nums) {
        int slow = 0, fast = 0, tooslow = 0;

        while (true) {
            slow = nums[slow];
            fast = nums[nums[fast]];

            if (slow == fast) {
                break;
            }
        }

        while (true) {
            slow = nums[slow];
            tooslow = nums[tooslow];

            if (slow == tooslow) {
                break;
            }
        }

        return tooslow;
    }
}
