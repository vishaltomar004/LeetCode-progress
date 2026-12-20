func containsNearbyDuplicate(nums []int, k int) bool {
    
    m := make(map[int]int)

    for i := 0; i < len(nums); i++ {
        if val, exists := m[nums[i]]; exists && i-val <= k {
            return true
        }
        m[nums[i]] = i
    }

    return false
}




