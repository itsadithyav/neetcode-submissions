class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;

        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        Stack<int[]> stack = new Stack<>();

        stack.add(intervals[0]);

        for (int i = 1; i < n; i++) {
            int[] pre = stack.peek();
            int[] curr = intervals[i];

            if (curr[0] <= pre[1]) {
                pre[1] = Math.max(pre[1], curr[1]);
            } else {
                stack.add(curr);
            }
        }
        return stack.toArray(new int[stack.size()][2]);
    }
}
