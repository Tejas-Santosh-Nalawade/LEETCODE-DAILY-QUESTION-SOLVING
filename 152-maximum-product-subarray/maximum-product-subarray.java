class Solution {
    public int maxProduct(int[] nums) {
        int maxProduct = nums[0];
        int maxSoFar = nums[0];
        int minSoFar = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int curr = nums[i];
            if (curr < 0) {
                int temp = maxSoFar;
                maxSoFar = minSoFar;
                minSoFar = temp;
            }
            maxSoFar = Math.max(curr, curr * maxSoFar);
            minSoFar = Math.min(curr, curr * minSoFar);
            maxProduct = Math.max(maxProduct, maxSoFar);
        }
        return maxProduct;
    }
}