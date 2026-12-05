class Solution {
    public String countAndSay(int n) {
        
        String s = "1" ;

        for(int i = 1 ; i < n ; i++){

            s = helper(s) ;
        }
        return s ;
    }

    String helper(String s){

        StringBuilder res = new StringBuilder() ;

        char c = s.charAt(0) ;
        int count = 1 ;

        for(int i = 1 ; i < s.length() ; i++){

            if(s.charAt(i) == c){

                count++;
            }else{
                res.append(count);
                res.append(c) ;
                c = s.charAt(i);
                count = 1 ;
            }
        }
        res.append(count);
        res.append(c);
        return res.toString() ;
    }
}