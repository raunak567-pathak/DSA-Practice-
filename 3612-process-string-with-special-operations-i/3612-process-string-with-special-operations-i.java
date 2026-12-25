class Solution {
    public String processStr(String s) {
        
        StringBuilder res= new StringBuilder() ;

        for(char c : s.toCharArray()){

            if(Character.isLowerCase(c)){

                res.append(c) ;
            }else if(c == '*'){

                if(res.length() > 0){

                    res.setLength(res.length() - 1 );
                }
            }else if( c == '#'){

                if(res.length() > 0){

                    res.append(res.toString());
                }
            }else if(c == '%'){

                if(res.length() > 0){

                    res.reverse();
                }
            }
        }
        return res.toString();
    }
}