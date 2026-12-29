class Solution {
    public boolean findRotation(int[][] mat, int[][] target) {
        
        int m = mat.length ;

        for(int i = 0 ; i < 4 ; i++){

            if(same(mat , target )){

                return true ;
            }

            mat = rotate(mat);
        }
        return false ;
    }

    private boolean same(int [][] a , int [][] b){

        int m = a.length ;

        for(int i = 0 ; i < m ; i++){

            for(int j = 0 ; j < m ; j++){

                if(a[i][j] != b[i][j]){

                    return false ;
                }
            }
        }
        return true ;
    }

    private int [][] rotate(int [][] mat){

        int m = mat.length ;

        int [][] res = new int [m][m] ;

        for(int i = 0 ; i < m ; i++){

            for(int j = 0 ; j < m ; j++){

                res[j][m-i-1] = mat[i][j];
            }
        }
        return res ;
    }
}