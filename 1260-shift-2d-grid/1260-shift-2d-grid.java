class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int n = grid.length;
        int m = grid[0].length;

        int [][] ans = new int[n][m];

        int total = n * m;
        k = k % total;
        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                int pos = (i * m + j + k) % total;

                int newr = pos / m ;
                int newc = pos % m;
                
                ans[newr][newc] = grid[i][j];
            }
        }
                List<List<Integer>> result = new ArrayList<>();
                for(int i = 0 ; i < n ; i++){
                    List<Integer> row = new ArrayList<>();
                    for(int j = 0 ; j < m ; j++){
                        row.add(ans[i][j]);
                    }
                    result.add(row);
                }
        return result;
    }
}