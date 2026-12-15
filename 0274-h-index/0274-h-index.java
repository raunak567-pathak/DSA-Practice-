class Solution {
    public int hIndex(int[] citations) {
        
        int n = citations.length ;

        int [] res = new int [n + 1 ] ;

        for(int i = 0 ; i < n ; i++){

            if(citations[i] > n )

            res[n]++;

            else

            res[citations[i]]++;
        }

        int count = 0 ;

        for(int i = res.length - 1 ; i >= 0 ; i--){

            count += res[i] ;

            if(count >= i ){

                return i ;
            }
        }

        return 0 ;
    }
}