class Solution {
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {

       return helper(nums , right)  - helper(nums , left - 1 ) ;
    }

    private int helper(int [] nums , int target){

        int total = 0 ;
        int count = 0 ;

        for(int num : nums){

            if(num <= target){

                count++;
                total += count ;
            }else{

                count = 0 ;
            }
        }
        return total ;
    }
}