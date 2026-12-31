class Solution {
    public int countTriplets(int[] arr) {
        

        int n = arr.length ;

        int count = 0 ;
        
        int xor = 0 ;

        Map<Integer,Integer> freq = new HashMap<>() ;

        Map<Integer,Integer> total = new HashMap<>() ;

        freq.put(0 , 1) ;

        total.put(0 , 0 ) ;

        for(int i = 0; i < n ; i++){

            xor ^= arr[i];

            if(freq.containsKey(xor)){

                count += freq.get(xor) * i - total.get(xor) ;
            }

            freq.put(xor ,  freq.getOrDefault(xor , 0 ) + 1 ) ;

            total.put(xor , total.getOrDefault(xor , 0) + ( i +  1)) ;
        }
        return count ;
    }
}