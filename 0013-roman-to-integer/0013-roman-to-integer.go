func romanToInt(s string) int {

   array := make([]int, len(s))

   for i:=0 ; i<len(s) ; i++  {
    if s[i] == 'I' {
 array[i] = 1
    }
    if s[i] == 'V' {
        array[i] = 5
    }
    if s[i] == 'X' {
        array[i] = 10
    }
    if s[i] == 'L' {
        array[i] = 50
    }
    if s[i] == 'C' {
        array[i] = 100
    }
    if s[i] == 'D' {
        array[i] = 500
    }
    if s[i] == 'M' {
        array[i] = 1000
    }

   }
sum :=0
   for i:= 0 ; i<len(array)-1 ; i++ {
       if array[i] < array[i+1] {
        sum -= array[i]
       } else {
        sum += array[i]
       }
   }

   sum += array[len(array) -1]
   return sum
}