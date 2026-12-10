class Solution {
    public boolean isFascinating(int n) {
        

        String strs = Integer.toString(n) + Integer.toString(2 * n) + Integer.toString(3 * n) ;

        Set<Integer> set = new HashSet<>() ;

        for(int i = 0 ; i < strs.length() ; i++){

            int curr = strs.charAt(i) - '0' ;

            if(curr == 0 ){

                return false ;
            }

            if(set.contains(curr)){
                return false ;
            }

            set.add(curr) ;
        }

        return set.size() == 9 ;
    }
}