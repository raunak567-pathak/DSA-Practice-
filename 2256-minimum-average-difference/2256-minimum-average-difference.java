class Solution {
    public int minimumAverageDifference(int[] nums) {
        

        int n = nums.length ;

        long sum = 0 ;

        for(int num : nums )sum += num ;


        long left = 0 ;

        long min = Long.MAX_VALUE  ;

        int ans = 0  ;

        for(int i = 0 ; i < n ; i++){

            left += nums[i] ;

            long leftavg = left / (i + 1 ) ;

            long rightavg = 0 ;

            if(i != n - 1 ) {

                rightavg = (sum - left ) / (n - i - 1 ) ;
            }

            long diff = Math.abs(rightavg - leftavg) ;

            if(diff < min ){

                min = diff ; 

                ans = i ;
            }
        }
        return ans ;
    }
}