func longestCommonPrefix(strs []string) string {
    
    if len(strs) == 0 {
		return ""
	}

    minLen := len(strs[0])
    var sb strings.Builder

    for i := 0 ; i< len(strs) ; i++ {
        minLen = min(len(strs[i]), minLen)
    }
    sb.Grow(minLen)

    for i :=0 ; i< minLen ; i++ {
          letter := strs[0][i]
          for _,s := range strs {
            if s[i] != letter {
                return sb.String()
            }
          }
          sb.WriteByte(letter)
    }

    return sb.String()



}