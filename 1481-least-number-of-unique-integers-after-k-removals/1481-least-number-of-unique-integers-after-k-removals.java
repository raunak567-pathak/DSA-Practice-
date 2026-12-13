class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        
        Map<Integer,Integer> map = new HashMap<>() ;

        for(int num : arr){

            map.put(num , map.getOrDefault(num , 0 ) + 1 ) ;
        }

        List<Integer> list = new ArrayList<>(map.values()) ;

        Collections.sort(list) ;

        int n = list.size() ;

        for(int i = 0 ; i < n  ; i++){

            if(k >= list.get(i)){

                k -= list.get(i) ;
            }else{

                return n - i ;
            }
        }
        return 0 ;
    }
}