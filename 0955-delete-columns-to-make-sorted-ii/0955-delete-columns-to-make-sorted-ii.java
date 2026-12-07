class Solution {
    public int minDeletionSize(String[] strs) {
        
        int count = 0 ;

        int n = strs.length ;
        
        boolean [] res = new boolean[ n - 1 ] ;

        for(int i = 0 ; i < strs[0].length() ; i++){

            boolean wrong = false ;


            for(int j = 0 ; j < n - 1 ; j++){

                if(!res[j] && strs[j].charAt(i) > strs[j + 1 ].charAt(i)) {

                    wrong = true ;

                    break ;
                }
            }

            if(wrong){

                count++;
            }
            else{

                for(int j = 0 ; j < n - 1 ; j++){

                    if(strs[j].charAt(i) < strs[j + 1].charAt(i)){

                        res[j] = true ;
                    }
                }
            }
        }
        return count ;
    }
}