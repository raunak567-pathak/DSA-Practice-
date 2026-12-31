class Solution {
    public int[] singleNumber(int[] nums) {
       int xor = 0;
       for(int num : nums) {
        xor ^= num;
       }
       int lowest = xor &(xor - 1);
       int [] result = new int[2];
       for(int num : nums){
        if((lowest & num) == 0){
            result[0] ^= num;
        }else{
            result[1] ^= num;
        }
       }
       return result;
    }
}