class Solution {
   
    public int secondHighest(String s) {
         int fmax = Integer.MIN_VALUE;
    int smax = fmax;
        for(int i =0 ; i< s.length() ; i++){
            char ch = s.charAt(i);
// System.out.println("ch : "+ ch + "smax : "  + smax + "fmax : " + fmax );
            if(Character.isDigit(ch)){
                int num = ch - '0';
                if(num > fmax ){
                    smax = fmax;
                    fmax = num;
                //    System.out.println("stage 2 : ch : "+ ch + " smax : "  + smax + " fmax : " + fmax ); 
                } else if( num > smax && num < fmax){
                    smax = num;
                }
            }
        }
if(smax==Integer.MIN_VALUE)
        return -1;

        return smax;
    }
}