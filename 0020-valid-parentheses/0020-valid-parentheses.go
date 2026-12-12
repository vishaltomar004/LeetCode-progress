func isValid(s string) bool {
    
    var stack []byte
    
   for i := 0; i < len(s); i++ {
		char := s[i]

		if len(stack) == 0 && (char == ')' || char == ']' || char == '}') {
			return false
		} else if len(stack) != 0 && ((stack[len(stack)-1] == '(' && char == ')') || (stack[len(stack)-1] == '[' && char == ']') || (stack[len(stack)-1] == '{' && char == '}')) {
			stack = stack[:len(stack)-1]
		} else if char == '(' || char == '[' || char == '{' {
			stack = append(stack, char)
		} else {
			return false
		}
	}

	return len(stack) == 0
}

//    Stack<Character> stack = new Stack<>();
//         for(int i =0 ; i<s.length() ; i++) {
//  System.out.println(s.charAt(i) + " i " + i);

//             if(stack.isEmpty() && (s.charAt(i) != '(' &&  s.charAt(i) != '[' && s.charAt(i) != '{')) {
//                 System.out.println("1 -- " + s.charAt(i));
//               return false;
//             } 

//             else if (!stack.isEmpty() &&( (stack.peek() == '(' && s.charAt(i) == ')')|| (stack.peek() == '{' && s.charAt(i) == '}') || (stack.peek() == '[' && s.charAt(i) == ']'))) {
//                stack.pop();
//                 System.out.println("2 -- ");
//             } else if(s.charAt(i) == ']' || s.charAt(i) == '}' || s.charAt(i) == ')' ){
//   System.out.println("3 -- ");
//  return false;
//             }
//             else {
//                  System.out.println("4 -- ");
//                 stack.push(s.charAt(i));
//             }
//         }

//         if(stack.isEmpty())
//         return true;
//          System.out.println("5 -- ");
//         return false;
//     }