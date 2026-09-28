class Solution {
    public String removeOuterParentheses(String s) {

StringBuilder sbr = new StringBuilder();

       int len = s.length();
       int open =0;
       int close =0;
       int start =0;
       int end =0;
       int index =0;

       while(index < len){
        char ch = s.charAt(index);
        if(ch == '('){
            open++;
        }
        else {
            close++;
        }
        index++;

        if(open == close){
                if(open !=1){
                    String newS = s.substring(start +1 , index-1);
                    System.out.println("newS" + newS);
                    sbr.append(newS);

                    
                }
    
                    start = index;
                    open = 0;
                    close=0;
                
        }
       } 
       return sbr.toString();
    }
}