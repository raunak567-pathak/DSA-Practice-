class Solution {
    public int maximumCandies(int[] candies, long k) {

        long sum = 0 ;

        int high = 0 ;

        for(int num : candies ){
            
        sum += num ;

        if(num > high){
        
        high = num ;
        }
        }

        if(sum < k)return 0;

        
        int low =  1;

        int res = 0 ;

        while(low <= high ){

            int mid = low + ((high - low ) >> 1 ) ;

            if(helper(candies , k , mid) ){

                res = mid ;
                low = mid + 1 ;
            }else{

                high = mid - 1;
            }
        }
        return res ;
    }

    private boolean helper(int [] candies , long k , int max){


        long count = 0 ;

        for(int num : candies){

            count += (num / max )  ;
        }

        return count >= k ;
    }
}