class Solution {
    public String largestEven(String s) {
        
        int last = -1 ;

        for(int i = s.length() - 1 ; i >= 0 ; i--){

            if(s.charAt(i) == '2'){
                last = i ;
                break;
            }
        }

        if(last == -1)return "" ;

        StringBuilder res = new StringBuilder() ;

        for(int i = 0 ; i <= last ; i++){

            res.append(s.charAt(i)) ;
        }
        return res.toString() ;
    }
}