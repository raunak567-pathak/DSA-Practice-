class Solution {
    public boolean isRobotBounded(String instructions) {

       int [][] dirc = {{0 , 1 } , {1 , 0} , {0 , -1 } , {-1 , 0 }} ;

       int x =  0 , y = 0 , i = 0 ;

       for(char c : instructions.toCharArray()){

        if(c == 'L'){

            i = (i + 3) % 4 ;
        }else if(c == 'R'){

            i = (i + 1 ) % 4 ;

        }else{

            x += dirc[i][0] ;
            y += dirc[i][1] ;

        }
       }

       return (x == 0 && y == 0) || (i != 0) ;
    }
}