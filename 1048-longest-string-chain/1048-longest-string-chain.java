class Solution {
    public int longestStrChain(String[] words) {

       Arrays.sort(words , (a , b ) -> a.length() - b.length() )  ;

       Map<String,Integer> map = new HashMap<>() ;
       int max = 1 ;

       for(String w : words){

        int curr = 1 ;

        for(int i = 0 ; i < w.length() ; i++){

            String prev = w.substring(0 , i ) + w.substring(i + 1 ) ;

            curr = Math.max(curr , map.getOrDefault(prev , 0 ) + 1 );
        }

        map.put(w , curr ) ;
        max = Math.max(max , curr );
       }
       return max ;
    }
}