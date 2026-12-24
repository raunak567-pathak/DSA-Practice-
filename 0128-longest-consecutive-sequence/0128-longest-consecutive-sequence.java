class Solution {
    public int longestConsecutive(int[] nums) {
        
        if(nums.length == 0){
            return 0 ;
        }

       int n = nums.length ;
       int count = 1 ;
       int max = 1 ;

    Set<Integer> set = new HashSet<>(n);

    for(int num : nums){

        set.add(num);
    }

    for(int num : set){

        if(!set.contains(num - 1)){

            int curr = num ;
            count = 1 ;

            while(set.contains(curr + 1)){

                count++;
                curr++;
            }
           
        }
         max = Math.max(max , count );
    }
    return max ;
    }
}