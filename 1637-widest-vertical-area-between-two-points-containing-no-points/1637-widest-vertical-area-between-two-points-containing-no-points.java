class Solution {
    public int maxWidthOfVerticalArea(int[][] points) {

       int n = points.length ;

       int []  x = new int [n] ;

       for(int i = 0 ; i < n ; i++){

        x[i] = points[i][0] ;
       }

       Arrays.sort(x) ;

       int max = 0 ; 

       for(int i = 1 ; i < n ; i++){

        int diff = x[i] - x[i - 1 ] ;

        if(diff > max){

            max = diff ;

            max = Math.max(max , diff);
        }
       }
       return max ;
    }
}