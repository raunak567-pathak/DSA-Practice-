class Solution {
    public int matrixScore(int[][] grid) {
        
        int m = grid.length ;
        int n = grid[0].length ;
        int ans = m ;

        for(int i = 1 ; i < n ; i++){
            
            int count = 0 ;

            for(int j = 0 ; j < m ; j++){


                if(grid[j][i] == grid[j][0]){

                    count++;
                }
            }

            int flip = m - count ;

            int best = count ;

            if(flip > best ){

                best = flip ;
            }

            ans = 2 * ans + best ;
        }

        return ans ;
    }
}