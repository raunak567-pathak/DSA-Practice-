class Solution {
    public int projectionArea(int[][] grid) {
        
        int xy = 0 ;
        int xz = 0 ;
        int yz = 0 ;

        for(int i = 0 ; i < grid.length ; i++){

            int m1 = 0 ;
            int m2 = 0 ;

            for(int j = 0 ; j < grid[0].length ; j++){

                m1 = Math.max(m1 , grid[i][j]);
                m2 = Math.max(m2 , grid[j][i]);

                if(grid[i][j] > 0)xy++;
            }
            xz += m1 ;
            yz += m2 ;
        }

        return xy + xz + yz ;
    }
}