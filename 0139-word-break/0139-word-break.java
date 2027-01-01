class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        
        if(s == null || s.length() == 0)return false ;

        int n = s.length() ;

        int max = 0 ;

        Set<String> set = new HashSet<>(wordDict) ; 

        for(String w : wordDict){

            if(w.length() > max){

                max = w.length() ;
            }
        }

        boolean [] dp = new boolean [ n  ] ;

        for(int i = 0 ; i < n ; i++){

            int start = Math.max(0 , i - max + 1 );
            for(int j = i  ; j >= start  ; j-- ){

                if(j > 0 && !dp[j-1]){
                    continue ;
                }

                if(set.contains(s.substring(j , i + 1 ))) {

                dp[i] = true ;

                break ;
                }
            }
        }
        return dp[n -1];
    }
}