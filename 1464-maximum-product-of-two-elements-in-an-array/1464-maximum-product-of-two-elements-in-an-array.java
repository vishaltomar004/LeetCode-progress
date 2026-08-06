class Solution {
    public int maxProduct(int[] nums) {
        
        
        int n = nums.length;
        int prev = nums[0];
        int curr = nums[1];

        for(int i =2 ; i<n ; i++){
            
        int cPrev = prev;
            prev = Math.max(cPrev , nums[i]);
            if(prev == nums[i]){

                curr = Math.max(cPrev , curr);
            } 
            else {
                curr = Math.max(nums[i] , curr);
            }

        }

        return (prev-1) * (curr-1);
    }
}