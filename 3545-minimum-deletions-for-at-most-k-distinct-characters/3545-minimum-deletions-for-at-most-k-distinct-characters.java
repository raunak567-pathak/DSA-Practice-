class Solution {
    public int minDeletion(String s, int k) {
        
        int n = s.length() ;

        int count = 0 ;

        int [] res = new int [26] ;

        for(char c : s.toCharArray()){

            res[c - 'a']++;
        }

        Arrays.sort(res) ;

        for(int i = 0 ; i < 26 - k ; i++){

            count += res[i] ;
        }

        return count ;
    }
}