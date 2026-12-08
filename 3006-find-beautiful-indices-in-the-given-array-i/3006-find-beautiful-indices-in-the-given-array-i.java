class Solution {
    public List<Integer> beautifulIndices(String s, String a, String b, int k) {
        
        List<Integer> res = new ArrayList<>() ;

        List<Integer> c1 = new ArrayList<>() ;

        List<Integer> c2 = new ArrayList<>() ;

        for(int i = 0 ; i <= s.length() - a.length() ; i++){

            if(s.substring(i , i + a.length()).equals(a)){

                c1.add(i) ;
            }
        }

        for(int j = 0 ; j <= s.length() - b.length() ; j++){

            if(s.substring(j , j + b.length()).equals(b)){

                c2.add(j) ;
            }
        }

        for(int i : c1 ){
            for(int j : c2 ){

                if(Math.abs(i - j ) <= k){
                    res.add(i);
                    break ;
                }
            }
        }

        res.sort(null) ;
        return res ;
    }
}