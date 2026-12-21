class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> list = new ArrayList<>();
        
       int start =0;
       if(nums.length == 1){
        list.add(String.valueOf(nums[0]));
return list;
       }
       if(nums.length == 0){
        return list;
       }
       for(int i =0; i<nums.length -1 ; i++){

        if(nums[i+1] != nums[i] +1){
            if(start == i){
                String s = String.valueOf(nums[i]);
                start = i+1;
                list.add(s);
            } else {
                // String s = String.valueOf(nums[start]) +"->"+String.valueOf(nums[i]);
                  String s = nums[start] +"->"+nums[i];
                  list.add(s);
                start = i+1;
            }
        }
        if(nums[i+1] == nums[i]+1 && (i +1) == nums.length -1){
           String s = nums[start] +"->"+nums[i+1];
           list.add(s); 
        }

         if(nums[i+1] != nums[i]+1 && (i +1) == nums.length -1){
           String s = String.valueOf(nums[i+1]);
           list.add(s); 
        }
       }

       return list;
    }
}