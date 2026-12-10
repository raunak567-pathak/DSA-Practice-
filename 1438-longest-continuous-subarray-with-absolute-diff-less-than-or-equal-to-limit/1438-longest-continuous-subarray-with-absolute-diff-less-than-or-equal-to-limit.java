class Solution {
    public int longestSubarray(int[] nums, int limit) {
        

        TreeMap<Integer,Integer> set = new TreeMap<>() ;

        int j = 0 , max = 0 ;

        for(int i = 0 ; i < nums.length ; i++){

            set.put(nums[i] , set.getOrDefault(nums[i] , 0 ) + 1 ) ;


            if(set.lastKey() - set.firstKey() > limit){

                set.put(nums[j] , set.get(nums[j]) - 1 )  ;

                if(set.get(nums[j]) == 0){

                    set.remove(nums[j]) ;
                }
                j++;
            }

            max = Math.max(max , i - j + 1 ) ;
        }

        return max ;
    }
}