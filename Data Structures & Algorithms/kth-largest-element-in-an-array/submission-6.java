class Solution {
    public int findKthLargest(int[] nums, int k) {

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        if (nums.length == 1) {
            return nums[0];
        }

        for (int i = 0; i < nums.length; i++) {
            minHeap.add(nums[i]);
        }

        int poll_num = nums.length - k;

        for (int i = 0; i < poll_num; i++) {
            minHeap.poll();
        }

        // System.out.println(minHeap);

        return minHeap.poll();

        // if (nums.length == 1) {
        //     return nums[0];
        // }

        // for (int i = 0; i < nums.length; i++) {
        //     while (minHeap.size() > k) {
        //         minHeap.poll();
        //     }
        //     minHeap.add(nums[i]);
        //     // System.out.println(minHeap);
        // }

        // minHeap.poll();

        // // System.out.println(minHeap);
        // return minHeap.peek();
    }
}
