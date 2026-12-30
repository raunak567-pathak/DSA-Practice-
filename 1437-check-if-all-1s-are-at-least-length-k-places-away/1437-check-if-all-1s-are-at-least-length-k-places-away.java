class Solution {
    public boolean kLengthApart(int[] nums, int k) {
        
        int n = nums.length ;

        int count = -1 ;

        for(int i = 0 ; i < n ; i++){

            if(nums[i] == 1){

                if(count != -1 && (i - count - 1 ) < k){

                    return false ;
                }
                count = i ;
            }
        }

        return true ;
    }
}