class Solution {
    public int romanToInt(String s) {
        
        Map<Character,Integer> map = new HashMap<>() ;

        map.put('I' , 1 ) ;
        map.put('V' , 5 ) ;
        map.put('X' , 10 ) ;
        map.put('L' , 50) ;
        map.put('C' , 100) ;
        map.put('D' , 500) ;
        map.put('M' , 1000 ) ;

        int res = 0 ;
        int pre = 0 ;
        int n = s.length() - 1 ;

        for(int i = n ; i >= 0 ; i--){

            char curr = s.charAt(i) ;
            int currval = map.get(curr) ;

            if(currval < pre){

                res -= currval;
            }else{

                res += currval  ;
                
            }

            pre = currval ;
        }
        
        return res ; 
    }
}