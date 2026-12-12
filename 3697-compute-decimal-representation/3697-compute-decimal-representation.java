class Solution {
    public int[] decimalRepresentation(int n) {
        
        List<Integer> list = new ArrayList<>() ;

        int prod = 1 ;

        while(n > 0 ){

            int digit = n % 10 ;

            if(digit != 0){

                list.add(digit * prod ) ;
            }
            n = n / 10 ;

            prod *= 10 ;
        }

        Collections.reverse(list ) ;

        int [] ans = new int [list.size()] ;

        for(int i = 0 ; i < list.size() ; i++){

            ans[i] = list.get(i) ;
        }
        return ans ;
    }
}