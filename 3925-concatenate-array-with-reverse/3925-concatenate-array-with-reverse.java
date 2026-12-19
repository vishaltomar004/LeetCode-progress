class Solution {
    public int[] concatWithReverse(int[] nums) {
        
        int l = nums.length;

        int ans[] = new int[l*2];

        for(int i =0; i<l ; i++){
            ans[i] = nums[i];
        }
int index = l;
        for(int i = l-1 ; i>=0 ; i--){
       ans[index] = nums[i];
       index++;
        }


        return ans;
    }
}