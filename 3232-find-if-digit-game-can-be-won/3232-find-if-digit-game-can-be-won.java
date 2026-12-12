class Solution {
    public boolean canAliceWin(int[] nums) {
        
        int n = nums.length ;

        int s = 0 ;

        int d = 0 ;

        for(int i = 0 ;  i < n ; i++){

            if(nums[i] < 10 ){

                s += nums[i] ;
            }else{

                d += nums[i] ;
            }
        }

        if(s == d){

            return false  ;
        }

        return true ;
    }
}