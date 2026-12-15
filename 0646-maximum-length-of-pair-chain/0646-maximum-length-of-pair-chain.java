class Solution {
    public int findLongestChain(int[][] pairs) {


     int count = 0 ;

     Arrays.sort(pairs , ( a , b ) -> Integer.compare(a[1] , b[1] )) ;

     int curr = Integer.MIN_VALUE ;

     for(int [] p : pairs )  {

        if(curr < p[0] ){

            curr = p[1] ;

            count++;
        }
     }

     return count ;
    }
}