class Solution {
    public void rotate(int[][] matrix) {
        
        int n = matrix.length ;

        for(int i = 0 ; i < n - 1  ; i++){
            for(int j = i + 1  ; j < n ; j++){

               int temp = matrix[i][j];
               matrix[i][j] = matrix[j][i];
               matrix[j][i]  = temp ;
            }
        }
        for(int i = 0 ; i < n ; i++){

            rev(matrix[i]) ;
        }
    }
    private void rev(int [] row ){

        int i = 0 ;
        int j = row.length - 1 ;

        while(i < j ){

            int temp = row[i];
            row[i] = row[j];
            row[j] = temp;
            i++;
            j--;
        }
    }
}