class Solution {
    public String findLongestWord(String s, List<String> dictionary) {
        
        int max = 0 ;

        String maxx = "" ;

        for(String w : dictionary){

            int len = helper(s , w ) ;

            if(len > max || (len == max && maxx.compareTo(w) > 0)){

                max = len ;
                maxx = w ;
            }
        }
        return maxx ;
    }

    public int helper(String s , String w ){

        for(int i = 0 , j = 0 ; i <= s.length() - 1 ; i++){

            if(s.charAt(i) == w.charAt(j)){

                j++;

                if(j == w.length()){

                    return j ;
                }
            }
        }
        return 0 ;
    }
}