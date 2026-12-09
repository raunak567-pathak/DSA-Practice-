class Solution {
    public int totalFruit(int[] fruits) {
        
        Map<Integer,Integer> map = new HashMap<>() ;

        int j = 0 , total = 0 , max = 0 ;

        for(int i = 0 ; i < fruits.length ; i++){

            map.put(fruits[i] , map.getOrDefault(fruits[i] , 0 ) + 1 ) ;

            total++;


            while(map.size() > 2 ){

                int f = fruits[j] ;

                map.put(f , map.get(f) - 1 ) ;

                total--;

                if(map.get(f) == 0){
                    map.remove(f) ;
                }
                j++;
            }
            max = Math.max(max , total);
        }
        return max ;
    }
}