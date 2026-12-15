class Solution {
    public int maxIceCream(int[] costs, int coins) {
        
        int max = 0 ;

        for(int num : costs ){

            if(max < num){

                max = num ;
            }
        }

        int [] freq = new int [max + 1 ] ;

        for(int num : costs ){

            freq[num]++;
        }

        int count = 0 ;

        for(int i = 1 ; i <= max ; i++){

            if(freq[i] == 0){
                continue ;
            }

            if(coins < 1){
                break ;
            }

            int ans = Math.min(freq[i] , coins / i );

            coins -= ans * i ;

            count += ans ;
        }

        return count ;
    }
}