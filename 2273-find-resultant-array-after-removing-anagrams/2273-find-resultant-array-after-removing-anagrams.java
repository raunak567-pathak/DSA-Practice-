class Solution {
    public List<String> removeAnagrams(String[] words) {
        
        List<String> list = new ArrayList<>() ;

        if(words == null || words.length == 0 )return list ;

        list.add(words[0]) ;

        for(int i = 1 ; i < words.length ; i++){

            String prev = list.get(list.size() - 1 ) ;

            String curr = words[i] ;

            if(!isSub(prev , curr )) {

            list.add(curr) ;
        }
    }
    return list ;
    }

    boolean isSub(String a , String b){

        if(a.length() != b.length())return false ;

        int [] count = new int [26] ;

        for(char c : a.toCharArray())
        count[c - 'a']++;
        for(char c : b.toCharArray())
        count[c - 'a']--;

        for(int val : count)
        if(val != 0)
        return false ;
        return true ;
    }

}