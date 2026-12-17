class Solution {
    public int compress(char[] chars) {
        
        int i = 0 ;

        int index = 0 ;

        while(i < chars.length){

            char curr = chars[i] ;

            int count = 0 ;


            while(i < chars.length && chars[i] == curr){

                i++;

                count++;
            }

            chars[index++] = curr ;

            if(count > 1 ){

                char [] arr = String.valueOf(count).toCharArray() ;

                for(char c : arr){

                    chars[index++] = c ;
                }
            }
        }
        return index ;

    }
}