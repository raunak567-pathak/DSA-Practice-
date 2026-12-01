class Solution {
    public String multiply(String num1, String num2) {
        
        if(num1 == null || num2 == null ){

            return "" ;
        }

        int m = num1.length() ;
        int n = num2.length() ;

        if(m == 0 || n == 0 || "0".equals(num1) || "0".equals(num2)){

            return "0" ;
        }

        int [] res = new int [m + n ] ;

        for(int i = m - 1 ; i >= 0 ; i--){
            for(int j = n -  1 ; j >= 0 ;j--){


                int prod = (num1.charAt(i) - '0') * (num2.charAt(j) - '0') ;

                    prod += res[i + j + 1 ] ;
                    res[i + j + 1 ] = prod % 10 ;
                    res[i + j] += prod / 10 ;
                }
            }
            StringBuilder sb = new StringBuilder() ;
            for(int s  : res) {

                if(sb.length() == 0 && s == 0){
                    continue ;
                }

                sb.append(s);
            }

            return sb.toString() ;
        
    }
}