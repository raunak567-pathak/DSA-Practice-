class Solution {
    public int minSteps(int n) {
        
        int count = 0 ;
        int fact = 2 ;

        while(n > 1 ){

            while(n % fact == 0){

                count += fact ;

                n /= fact ;
            }

            fact++;
        }
        return count ;
    }
}