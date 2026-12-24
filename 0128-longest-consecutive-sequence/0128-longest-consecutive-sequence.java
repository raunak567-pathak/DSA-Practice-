class Solution {
    public int longestConsecutive(int[] nums) {
        
        if(nums.length == 0){
            return 0 ;
        }

       int n = nums.length ;
       int max =  0 ;
       Map<Integer,Integer> map = new HashMap<>();

       for(int num : nums){

        if(map.containsKey(num)){

            continue ;
        }

        int left = map.getOrDefault(num - 1 , 0);
        int right = map.getOrDefault(num + 1 , 0);

        int curr = left + right + 1 ;

        map.put(num , curr) ;

        max = Math.max(max , curr );

        map.put(num - left , curr);
        map.put(num + right , curr);
       }
       return max ;
    }
}