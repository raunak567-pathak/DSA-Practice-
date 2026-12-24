class Solution {
    public int countCharacters(String[] words, String chars) {
        
        Map<Character,Integer> map = new HashMap<>();
        for(char c : chars.toCharArray()){

            map.put(c , map.getOrDefault(c , 0 ) + 1 );
        }
        int count = 0 ;
        for(String w : words){

            Map<Character,Integer> res = new HashMap<>(map);
            for(char c : w.toCharArray()){

                if(res.containsKey(c) && res.get(c) != 0){
                    res.put(c , res.get(c) - 1 );
                }else{
                    count -= w.length();
                    break ;
                }
            }
            count += w.length();
        }
        return count ;
    }
}