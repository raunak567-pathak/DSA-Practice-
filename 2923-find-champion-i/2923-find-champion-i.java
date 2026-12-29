class Solution {
    public int findChampion(int[][] grid) {
        
        int count = 0 ;

        int m = grid[0].length ;

        for(int i = 0 ; i < m ; i++){

            if(count == i){

                continue ;
            }

            if(grid[count][i] == 0){

                count = i ;
            }
        }
        
        return count ;
    }
}