class Solution {
    public int minSteps(String s, String t) {
        
        if(s.equals(t)){

            return 0 ;
        }

        int [] count = new int [26] ;

        int n = s.length() ;

        for(int i = 0 ; i < n ; i++){

            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        int ans = 0 ;

        for(int val : count){

            if(val > 0){

                ans += val ;
            }
        }
        return ans ;
    }
}