func maxDepth(s string) int {
    
   o := 0
  
    maxi  :=0

    for _, char := range s {
        if char == '(' {
         o++
        } else if char == ')'{
             if o > maxi {
                maxi = o
             }
              o--
        }
    }
    return maxi
}