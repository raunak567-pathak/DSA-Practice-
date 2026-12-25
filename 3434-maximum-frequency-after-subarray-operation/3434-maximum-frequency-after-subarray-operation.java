class Solution {
    public int maxFrequency(int[] nums, int k) {
        
        int count = 0 ;

        for(int num : nums){

            if(num == k){

                count++;
            }
        }

        int max = count ;

        for(int i = 1 ; i <= 50 ; i++){

            if(i == k){

                continue ;
            }

            int curr = 0 ;
            int best = 0 ;

            for(int num : nums){

                if(num == i){
                    curr++;
                }else if( num == k ) {

                    curr--;
                }

                if(curr < 0){

                    curr = 0 ;
                }

                if(curr > best ){

                    best = curr ;
                }

                 if(count + best > max){

                max = count + best ;
            }
            }
        }
        return max ;
    }
}