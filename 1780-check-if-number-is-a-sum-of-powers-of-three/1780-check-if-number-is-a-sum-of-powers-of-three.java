class Solution {
    public boolean checkPowersOfThree(int n) {
        
        while(n >= 3 ){

            if(n % 3 == 2){
                return false ;
            }else{

                n /= 3 ;
            }
        }

        return n != 2 ;
    }
}