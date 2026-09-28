func removeOuterParentheses(s string) string {
    var sbr strings.Builder

 
   open :=0
   close :=0
   start := 0
   

  for index , char := range s {
     if char == '(' {
        open++;
     } else {
        close++;
     }
     if open == close {
        if open !=1 {
            newS := s[start +1 : index]
            sbr.WriteString(newS)
        }
        open = 0
        close =0
        start = index+1
     }
  }
  return sbr.String()

}

//StringBuilder sbr = new StringBuilder();

    //    int len = s.length();
    //    int open =0;
    //    int close =0;
    //    int start =0;
    //    int end =0;
    //    int index =0;

    //    while(index < len){
    //     char ch = s.charAt(index);
    //     if(ch == '('){
    //         open++;
    //     }
    //     else {
    //         close++;
    //     }
    //     index++;

    //     if(open == close){
    //             if(open !=1){
    //                 String newS = s.substring(start +1 , index-1);
    //                 System.out.println("newS" + newS);
    //                 sbr.append(newS);

                    
    //             }
    
    //                 start = index;
    //                 open = 0;
    //                 close=0;
                
    //     }
    //    } 
    //    return sbr.toString();