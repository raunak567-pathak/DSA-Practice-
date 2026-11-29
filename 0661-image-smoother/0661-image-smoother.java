class Solution {
    public int[][] imageSmoother(int[][] img) {
        
        int m = img.length ;
        int n = img[0].length ;
        int [][] res = new int[m][n] ;


        for(int i = 0; i < m ;i++){
            for(int j = 0 ; j < n ; j++){

                int sum = 0 ;
                int count = 0 ;


                for(int l = Math.max(0 , i - 1) ; l < Math.min(m , i + 2 ) ; l++){
                    for(int k = Math.max(0 , j- 1) ; k < Math.min(n , j + 2 ) ; k++ ){

                        sum += img[l][k];
                        count += 1 ;
                    }
                }

                res[i][j] = sum / count ;
            }
        }
        return res ;
    }
}