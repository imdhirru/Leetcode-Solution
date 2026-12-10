class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int s = 0;
        int e = 0;

        Deque<Integer> dq = new ArrayDeque<>();
        int[] res = new int[n - k + 1];

        while (e < n) {
            while (!dq.isEmpty() && nums[dq.peekLast()] < nums[e]) {
                dq.pollLast();
            }
            dq.offerLast(e);
            if (e - s + 1 == k) {
                res[s] = nums[dq.peekFirst()];
                if (dq.peekFirst() == s) {
                    dq.pollFirst();
                }
                s++;
            }
            e++;
        }

        return res;
    }
}