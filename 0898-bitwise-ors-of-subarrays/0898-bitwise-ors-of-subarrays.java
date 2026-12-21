class Solution {
    public int subarrayBitwiseORs(int[] arr) {
        
        Set<Integer> set = new HashSet<>() ;

        Set<Integer> ans = new HashSet<>() ;

        for(int num : arr){

            Set<Integer> res = new HashSet<>() ;

            res.add(num) ;

            for(int x : ans){

                res.add(x | num ) ;
            }

            ans = res ;

            set.addAll(ans);
        }
        return set.size() ;
    }
}