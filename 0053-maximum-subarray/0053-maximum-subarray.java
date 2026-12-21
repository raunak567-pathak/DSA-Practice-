class Solution {
    public int maxSubArray(int[] nums) {
        
        int max = Integer.MIN_VALUE  ;
        int sum = 0 ;
        int n = nums.length ;

        int tempstart = 0 ;
        int ansstart = 0 ;
        int ansend = 0 ;



        for(int i = 0 ; i <  n ; i++){

            if(sum == 0){

                tempstart = i ;
            }
            sum += nums[i];

            if(sum > max ){

                max = sum ;

                ansstart = tempstart ;
                ansend = i ;
            }
            if(sum < 0){
                sum = 0 ;
            }
        }
        int[] subArray = Arrays.copyOfRange(nums, ansstart, ansend + 1);
        System.out.println("Subarray: " + Arrays.toString(subArray));
       return max;
    }
}