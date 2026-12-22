class Solution {
    public int findPermutationDifference(String s, String t) {
        
        int count = 0 ;

        for(int i = 0 ; i < s.length() ; i++){

            char c = s.charAt(i) ;
            int ind = t.indexOf(c) ;

            count += Math.abs(i - ind ) ;
        }
        return count ;
    }
}