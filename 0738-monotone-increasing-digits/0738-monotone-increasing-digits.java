class Solution {
    public int monotoneIncreasingDigits(int n) {
        
        char [] arr = String.valueOf(n).toCharArray() ;

        int m = arr.length ;


        for(int i = m - 1 ; i >  0 ; i--){

            if(arr[i] < arr[i-1]){

                arr[i-1]--;
                m = i ;
            }
        }

        for(int i = m ; i < arr.length ; i++){

            arr[i] = '9' ;

        }

        return Integer.parseInt(new String(arr)) ;
    }
}