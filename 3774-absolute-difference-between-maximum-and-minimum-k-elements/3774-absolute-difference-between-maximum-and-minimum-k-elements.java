class Solution {
    public int absDifference(int[] nums, int k) {
        

        Arrays.sort(nums) ;
        int sum1 = 0 ;
        int n = nums.length ;
        int sum2 = 0 ;
        for(int i = 0 ; i < k ; i++){

            sum1 += nums[i] ;
            sum2 += nums[n-i-1] ;
        }

        return Math.abs(sum2 - sum1 ) ;
    }
}