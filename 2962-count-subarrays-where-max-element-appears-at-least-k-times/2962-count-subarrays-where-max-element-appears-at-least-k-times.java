class Solution {
    public long countSubarrays(int[] nums, int k) {
        
        int max = Integer.MIN_VALUE ;

        for(int num : nums)max = Math.max(max , num ) ;


        long res = 0 ;

        int j = 0 ;

        long count = 0 ;


        for(int i = 0 ; i < nums.length ; i++){

            if(nums[i] == max){

                count++;
            }

            while(count == k){

                if(nums[j] == max){

                    count--;
                }

                j++;
            }

            res += j ;
        }
        return res ;
    }
}