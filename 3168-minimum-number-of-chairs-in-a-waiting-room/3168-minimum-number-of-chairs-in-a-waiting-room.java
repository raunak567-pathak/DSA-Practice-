class Solution {
    public int minimumChairs(String s) {
        
        int count = 0 ;
        int max = 0 ;

        for(char c : s.toCharArray()){

            if(c == 'E'){

                count++;
                max = Math.max(max , count ) ;
            }else{

                count--;
            }
        }
        return max ;
    }
}