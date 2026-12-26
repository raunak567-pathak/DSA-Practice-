class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) {
        
        int m = boxGrid.length ;
        int n = boxGrid[0].length ;

        char [][] count = new char [n][m] ;


        for(int i = 0 ; i < m ; i++){

            int drop = n - 1 ;
            int col = m - i - 1 ;

            for(int j = n - 1; j >= 0 ; j--){

                char cell = boxGrid[i][j] ;

                if(cell == '*'){

                    count[j][col] = '*' ;

                    drop = j - 1;


                }else if( cell == '#') {

                    count[drop][col] = '#' ;

                    drop--;
                }
            }
        }

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m  ; j++){

                if(count[i][j] == 0){

                    count[i][j] = '.';
                }
            }
        }
        return count ;
    }
}