func twoSum(nums []int, target int) []int {

    // l :=len(nums)
    // ans := make([]int, 2)
    // for i :=0; i< l ;i++ {
    //     for j := i+1 ; j< l ; j++ {
    //         if( nums[i] + nums [j] == target){
    //             ans[0] = i
    //             ans[1] = j
    //             return ans 
    //         }
    //     }
    // } 
    // return ans

    l := len(nums)

    map1 := make(map[int]int)
   ans := make([]int,2)
    for i :=0 ; i< l ; i++ {
       val,exists := map1[nums[i]]
       if exists {
        ans[0] =val
        ans[1] =i
        break;
       } else {
        number := target -nums[i]
        map1[number] = i
       }
        
    }
return ans;
}