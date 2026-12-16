class Solution {
    public int minElement(int[] nums) {
        int n = nums.length ;
        int min = Integer.MAX_VALUE;
        int [] res = new int [n];

        for(int i = 0 ; i < n ; i++){
             int digit = 0 ;
            while(nums[i] > 0){

                 digit = digit +  nums[i] % 10;
                nums[i] = nums[i] / 10 ;
            }
         if(digit < min){
                    min = digit;
                }
        }
        return min;
    }
}