class Solution {
    public int numMatchingSubseq(String s, String[] words) {
        
        int count = 0 ;
        Map<String,Boolean> map = new HashMap<>() ;

        for(String w : words) {
            if(!map.containsKey(w)){
                if(isSub(w , s)){
                    count++;
                    map.put(w , true);
                }else{
                    map.put(w , false);
                }
            }else{
                if(map.get(w)){
                    count++;
                }
            }
        }
        return count ;
    }

    boolean isSub(String word , String s){
        int i = 0 , j = 0 ;

        while(i <  word.length() && j < s.length()){
            if(word.charAt(i) == s.charAt(j)){
                i++;
            }
            j++;
        }
        return (i == word.length()) ;
    }
}