class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        

        int total = 1 << nums.length ;

        List<List<Integer>> list = new ArrayList<>(total);

        for(int i = 0 ; i < total  ; i++){

            List<Integer> res = new ArrayList<>() ;

            for(int j = 0 ; j < nums.length ; j++){

                if( ( i & ( 1 << j)  ) != 0  ){

                    res.add(nums[j]);
                }
            }
            list.add(res);
        }
        return list ;
    }
}