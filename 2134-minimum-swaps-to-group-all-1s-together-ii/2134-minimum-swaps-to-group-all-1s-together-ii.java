class Solution {
    public int minSwaps(int[] nums) {
        int n = nums.length ;

        int totalones = 0 ;

        for(int num : nums){
            if(num == 1)totalones++;
        }

        if(totalones == 0 || totalones == n)return 0 ;

        int curr = 0 ;

        for(int i = 0 ; i < totalones ; i++){
            if(nums[i] == 1)curr++;
        }

        int max = curr ;

        for(int i = totalones ; i < n + totalones ; i++){
            if(nums[i % n ] == 1)curr++;

            if(nums[(i - totalones) % n] == 1)curr--;

            max = Math.max(max , curr);
        }
        return totalones - max;
    }
}