class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int[] ans = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            boolean found = false;

            // Search to the right
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] > nums[i]) {
                    ans[i] = nums[j];
                    found = true;
                    break;
                }
            }

            // Circular search from the beginning
            if (!found) {
                for (int k = 0; k < i; k++) {
                    if (nums[k] > nums[i]) {
                        ans[i] = nums[k];
                        found = true;
                        break;
                    }
                }
            }

            // No greater element found
            if (!found) {
                ans[i] = -1;
            }
        }

        return ans;
    }
}