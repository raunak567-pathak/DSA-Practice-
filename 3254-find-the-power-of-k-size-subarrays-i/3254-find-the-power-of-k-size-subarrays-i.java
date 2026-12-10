class Solution {
    public int[] resultsArray(int[] nums, int k) {
        
        int n = nums.length ;

        int [] count = new int [n - k +  1 ] ;

        if(k == 1 ){

            for(int i = 0 ; i < n ; i++){

                count[i] = nums[i] ;
            }

            return count ;
        }

        int res = 1 ;

        for(int i = 1 ; i < n ; i++){

            if(nums[i] == nums[i-1 ] + 1 ){
            res++;
        }else{
            res = 1 ;
        }

        if(i >= k - 1 ){
            if(res >= k){

                count[i-k + 1 ] = nums[i] ;
            }else{
                count[i-k+1] = -1;
            }
        }
    }
    return count ;
    }
}