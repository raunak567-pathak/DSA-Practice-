class Solution {
    public String findCommonResponse(List<List<String>> responses) {
        
        Map<String,Integer> map = new HashMap<>() ;

        for(List<String> s1 : responses){

            Set<String> set = new HashSet<>() ;

            for(String s : s1){

                set.add(s) ;
            }

            for(String r : set){

                map.put(r , map.getOrDefault(r , 0  ) + 1 ) ;
            }
        }
        String res = "" ;

        int count = 0 ;

        for(String num : map.keySet()){

            int freq = map.get(num) ;

            if(freq > count ){

                count = freq ;

                res = num  ;
            }else if(count == freq ){

                if(num.compareTo(res) < 0 ){

                    res = num ;
                }
            }
        }
        return res ;
    }
}