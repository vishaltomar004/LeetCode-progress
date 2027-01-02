func secondHighest(s string) int {
     runes := []rune(s)
     smax := math.MinInt
     fmax := math.MinInt

     for  i:= 0 ; i < len(s) ; i++ {

       ch := runes[i]
        if unicode.IsDigit(ch) {
            digit := int(ch - '0')
            if(digit > fmax){
                smax = fmax;
                fmax = digit
            } else if digit > smax && digit < fmax {
                     smax = digit
            }
        }
     }

     if smax == math.MinInt{
        return -1;
     }
     return smax
     
}