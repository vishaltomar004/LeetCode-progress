class Solution {
    public int maxProduct(int[] nums) {
        
        Arrays.sort(nums);
        int n = nums.length;
        int last = nums[n-1] -1;
        int secondLast = nums[n-2] -1;

        int f = nums[0] -1;
        int sf = nums[1] -1;

        return Math.max((f*sf) , (last * secondLast));
    }
}