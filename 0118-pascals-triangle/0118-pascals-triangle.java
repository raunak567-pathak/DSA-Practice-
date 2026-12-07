class Solution {
    public List<List<Integer>> generate(int numRows) {
        
        List<List<Integer>> list = new ArrayList<List<Integer>>() ;

        List<Integer> res , prev = null ;


        for(int i = 0 ; i < numRows ; i++){

            res = new ArrayList<Integer>() ;

            for(int j = 0 ; j <= i ; j++){

                if(j == 0 || j == i ){

                    res.add(1) ;
                }else{

                    res.add(prev.get(j - 1 ) + prev.get(j)) ;
                }
            }

            prev = res ; 
            list.add(res) ;
        }
        return list ;
    }
}