func concatWithReverse(nums []int) []int {
    
    l := len(nums)
xl := 2 * l
  ans := make([]int, xl)

for i :=0 ; i<l ; i++ {
    ans[i] = nums[i]
    ans[xl-1-i] = nums[i];
    fmt.Println(i , l-1-i)
}

return ans
}


// int l = nums.length;

//         int ans[] = new int[l*2];

//         for(int i =0; i<n ; i++){
//             ans[i] = nums[i];
//         }
// int index = l;
//         for(int i = l ; i>=0 ; i--){
//        ans[index] = nums[i];
//         }


//         return ans;
//     }