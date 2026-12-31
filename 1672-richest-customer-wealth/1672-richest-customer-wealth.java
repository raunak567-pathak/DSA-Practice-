class Solution {
    public int maximumWealth(int[][] accounts) {
        
        int max = 0 ;

        for(int [] p : accounts){

            int sum = 0 ;


            for(int num : p){

                sum += num ;

                max = Math.max(max , sum );
            }
        }
        return max ;
    }
}