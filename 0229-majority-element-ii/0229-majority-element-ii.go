func majorityElement(nums []int) []int {
    
    var arr []int
    mapa := make(map[int]int)
 compa := len(nums) /3

    for _,number := range nums {
        value , exists := mapa[number]
        if exists {
            mapa[number] = value+1
        } else {
            mapa[number] =1
        }
    }

    for key , value := range mapa {
       if value > compa {
        arr = append(arr ,key )
       }
    }
    return arr
 
}