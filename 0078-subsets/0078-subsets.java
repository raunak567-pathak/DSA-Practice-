class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        

        int total = 1 << nums.length ;

        List<List<Integer>> list = new ArrayList<>(total) ;

        list.add(new ArrayList<>()) ;

        for(int i = 0 ; i < nums.length ; i++){

            int curr = list.size() ;

            for(int j = 0 ; j < curr ; j++){

                List<Integer> res = new ArrayList<>(list.get(j)) ;

                res.add(nums[i]);
                list.add(res) ;
            }
        }
        return list ;
    }
}