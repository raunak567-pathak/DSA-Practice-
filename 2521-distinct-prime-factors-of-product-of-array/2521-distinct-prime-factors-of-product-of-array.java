class Solution {
    public int distinctPrimeFactors(int[] nums) {
        
        Set<Integer> set = new HashSet<>() ;

        for(int num : nums ){

            int d = 2 ;
            int temp = num ;

            while(d * d <= temp ){

                if(temp % d == 0){

                    set.add(d) ;

                    while(temp % d == 0){

                        temp /= d ;
                    }
                }
                d++;
            }

            if(temp > 1 ){
                set.add(temp);
            }
        }
        return set.size() ;
    }
}