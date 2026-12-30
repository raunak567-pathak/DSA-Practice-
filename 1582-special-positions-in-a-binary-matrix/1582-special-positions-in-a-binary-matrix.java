class Solution {
    public int numSpecial(int[][] mat) {
        
        int m = mat.length ;

        int n = mat[0].length ;

        int count = 0 ;

        int [] r = new int [m];
        int [] c = new int [n] ;

        for(int i = 0 ; i < m ; i++){
            for(int j = 0; j < n ; j++){

                r[i] += mat[i][j] ;

                c[j] += mat[i][j] ;
            }
        }

        for(int i = 0 ; i < m ; i++){

            for(int j = 0 ; j < n ; j++){

                if(mat[i][j] == 1 && r[i] == 1 && c[j] == 1){

                    count++;
                }
            }
        }
        return count ;
    }
}