class Solution {
    public int findLUSlength(String[] strs) {
        
        int max = -1 ;

        for(int i = 0 ; i < strs.length ; i++){

            boolean flag = false ;

            int curr = strs[i].length() ;

            for(int j = 0 ; j < strs.length; j++ ){

                if(i != j && sub(strs[i] , strs[j])){

                    flag = true ;

                    break ;
                }
            }

            if(!flag){

                max = Math.max(max , curr ) ;
            }
        }
        return max ;
    }

    boolean sub(String a , String b){

        if(a.equals(b))return true ;

        int i = 0 , j = 0 ;

        while(i < a.length() && j < b.length()){

            if(a.charAt(i) == b.charAt(j)){

                i++;
            }

            j++;
        }

        return i == a.length() ;
    }
}