class Solution {
    public boolean isValid(String s) {
        
        Stack<Character> stack = new Stack<>();
        for(int i =0 ; i<s.length() ; i++) {
 System.out.println(s.charAt(i) + " i " + i);

            if(stack.isEmpty() && (s.charAt(i) != '(' &&  s.charAt(i) != '[' && s.charAt(i) != '{')) {
                System.out.println("1 -- " + s.charAt(i));
              return false;
            } 

            else if (!stack.isEmpty() &&( (stack.peek() == '(' && s.charAt(i) == ')')|| (stack.peek() == '{' && s.charAt(i) == '}') || (stack.peek() == '[' && s.charAt(i) == ']'))) {
               stack.pop();
                System.out.println("2 -- ");
            } else if(s.charAt(i) == ']' || s.charAt(i) == '}' || s.charAt(i) == ')' ){
  System.out.println("3 -- ");
 return false;
            }
            else {
                 System.out.println("4 -- ");
                stack.push(s.charAt(i));
            }
        }

        if(stack.isEmpty())
        return true;
         System.out.println("5 -- ");
        return false;
    }
}