func summaryRanges(nums []int) []string {
    
    var list []string

    start :=0
     if len(nums) == 1 {
        s := strconv.Itoa(nums[0])
        list = append(list , s)
        return list
     }
     if len(nums) ==0 {
        return list
     }

     for i :=0; i< len(nums) -1 ; i++ {

        if nums[i+1] != nums[i] +1 {
            if start == i {
                 s := strconv.Itoa((nums[i]))
                start = i+1
                list = append(list , s)
            } else {
                 s := strconv.Itoa(nums[start]) + "->" + strconv.Itoa(nums[i])
                list = append(list,s)
                start = i+1
            }
        }
        if nums[i+1] == nums[i] +1 && (i+1) == len(nums) -1 {
             s:=strconv.Itoa(nums[start] )+ "->"+ strconv.Itoa(nums[i+1])
             list = append(list , s)
        }
        if nums[i+1] != nums[i] +1 && (i+1) == len(nums) -1 {
            s:= strconv.Itoa(nums[i+1])
            list = append(list , s)
        }
     }

return list
}


      