class Solution {
    public String winningPlayer(int x, int y) {
        
        int d = y / 4 ;

        int t = Math.min(x , d ) ;

        if(t % 2 == 0){

            return "Bob" ;
        }else

        return "Alice" ;
    }
}