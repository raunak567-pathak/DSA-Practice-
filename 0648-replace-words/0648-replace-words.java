class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {
        
        Set<String> set = new HashSet<>(dictionary) ;

            String [] word = sentence.split(" ");

            StringBuilder res = new StringBuilder() ;

            for(String w : word ){

                if(res.length() > 0){

                    res.append(" ");
                }
                res.append(helper(w , set ));
            }
        return res.toString();
    }

    String helper(String w  , Set<String> set){

        for(int i = 1 ; i < w.length() ; i++){

            String pre = w.substring(0 , i );

            if(set.contains(pre)){
                return pre ;
            }
        }
        return w ;
    }
}