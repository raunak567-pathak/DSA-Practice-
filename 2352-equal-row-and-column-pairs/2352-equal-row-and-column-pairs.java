class Solution {
    public int equalPairs(int[][] grid) {
        
        int m = grid.length ;

        int count = 0 ;


        for(int i = 0 ; i < m ; i++){

            for(int j = 0 ; j < m ; j++){

                boolean match = true ;

                for(int k = 0 ; k < m ; k++){

                    if(grid[i][k] != grid[k][j]){

                        match = false ;
                        break ;
                    }
                }
                if(match)count++;
            }
        }
        return count ;
    }
}