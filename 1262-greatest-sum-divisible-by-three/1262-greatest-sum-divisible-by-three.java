class Solution {
    public int maxSumDivThree(int[] nums) {
        
        int [] dp = new int [3] ;

        for(int num : nums ){

            int [] temp = dp.clone() ;

            for(int i = 0 ; i < 3 ; i++){

                int sum = dp[i] + num ;

                temp[sum % 3 ] = Math.max(temp[sum % 3 ] , sum) ;
            }

            dp = temp ;
        }

        return dp[0] ;
    }
}