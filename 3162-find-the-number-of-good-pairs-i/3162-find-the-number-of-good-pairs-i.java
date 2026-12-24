class Solution {
    public int numberOfPairs(int[] nums1, int[] nums2, int k) {
        
        Map<Integer,Integer> map = new HashMap<>();

        for(int num : nums2){

            map.put(num , map.getOrDefault(num , 0) + 1 );
        }

        if(k == 0){
            return 0 ;
        }
        long count = 0 ;

        for(int num : nums1 ){

            if(num % k != 0){
                continue ;
            }

            int target = num / k ; 

            for(int i = 1 ; i * i <= target ; i++){

                if(target % i == 0){

                    count += map.getOrDefault(i , 0 ) ;

                    int other = target / i ;

                    if(other != i){

                        count += map.getOrDefault(other , 0 );
                    }
                }
            }
        }
        return (int)count ;
    }
}