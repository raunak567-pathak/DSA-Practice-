class Solution {
    public boolean closeStrings(String word1, String word2) {
        

        int m = word1.length() ;
        int n = word2.length() ;

        if(m != n){

            return false ;
        }

        int [] w1 = new int [26] ;
        int [] w2 = new int [26] ;

        for(char c : word1.toCharArray()){

            w1[c - 'a']++;
        }

        for(char c : word2.toCharArray()){

            w2[c - 'a']++;
        }

        for(int i = 0 ; i < 26 ; i++){

            if(( w1[i] == 0 && w2[i]  != 0)  || ( w1[i] != 0 && w2[i] == 0)){

                return false ;
            }
        }

        Map<Integer,Integer> map = new HashMap<>() ;

        for(int num : w1){

            if(num > 0){

                map.put(num , map.getOrDefault(num , 0 ) + 1 ) ;
            }
        }

        for(int num : w2){

            if(num > 0){

                if(!map.containsKey(num)){

                    return false ;
                }

                map.put(num , map.get(num) - 1  ) ;

                if(map.get(num) == 0){

                    map.remove(num) ;
                }
            }
        }
        return map.size() == 0 ;
    }
}