class Solution {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {

      int n = arr.length ;

      int []   res = new int [n + 1 ] ;

      for(int num : arr){

        res[Math.min(num , n )]++;
      }

      int max = 0 ;

      for(int i = 1 ; i <= n ; i++){

        max = Math.min(max + res[i] , i ) ;
      }
      return max ;
    }
}