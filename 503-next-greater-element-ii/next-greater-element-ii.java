import java.util.Arrays;
import java.util.Stack;

class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        Arrays.fill(result, -1);

        Stack<Integer> stack = new Stack<>(); // Stores indices in monotonic decreasing order of nums[idx]

        for (int i = 0; i < 2 * n; i++) {
            int currIdx = i % n;

            while (!stack.isEmpty() && nums[stack.peek()] < nums[currIdx]) {
                int poppedIdx = stack.pop();
                result[poppedIdx] = nums[currIdx];
            }

            if (i < n) {
                stack.push(currIdx);
            }
        }

        return result;
    }
}