func findTheDifference(s string, t string) byte {

   
   sByte := []byte(s)
   tByte := []byte(t)

   slices.Sort(sByte)
   slices.Sort(tByte)

   for i:=0 ; i< len(s) ; i++ {
    if sByte[i] != tByte[i]{
    return tByte[i]
    }
   }  

   return tByte[len(t) -1]
}


//  char ss[] = s.toCharArray();
//         char tt[] = t.toCharArray();
// Arrays.sort(ss);
// Arrays.sort(tt);
//         for(int i =0 ; i<s.length() ; i++){

//             if(ss[i] != tt[i])
//             return tt[i];
//         }

//         return tt[tt.length -1];
//     }