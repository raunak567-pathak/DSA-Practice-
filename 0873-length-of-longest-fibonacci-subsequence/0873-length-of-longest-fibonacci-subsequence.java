class Solution {
    public int lenLongestFibSubseq(int[] arr) {
        
        int n = arr.length ;

        Set<Integer> set = new HashSet<>() ;

        for(int num : arr){

            set.add(num);
        }

        int max = 0 ;
        for(int i = 0 ; i < n ; i++){
            for(int j = i + 1 ; j < n ; j++){

                int a = arr[i] ;
                int b = arr[j] ;

                int len  = 2 ;

                while(set.contains(a + b )){

                    int c = a + b ;

                    a = b ; 
                    b = c ;
                    len++;
                }
                if(len >= 3){
                    max = Math.max(max , len);
                }
            }
        }
        return max ;
    }
}