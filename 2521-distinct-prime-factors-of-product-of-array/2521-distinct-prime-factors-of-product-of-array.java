class Solution {
    public int distinctPrimeFactors(int[] nums) {
        
        Set<Integer> set = new HashSet<>() ;

        for(int num : nums ){

            int d = 2 ;
           // int temp = num ;

            while(d * d <= num ){

                if(num % d == 0){

                    set.add(d) ;

                    while(num % d == 0){

                        num /= d ;
                    }
                }
                d++;
            }

            if(num > 1 ){
                set.add(num);
            }
        }
        return set.size() ;
    }
}