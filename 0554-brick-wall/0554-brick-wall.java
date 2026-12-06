class Solution {
    public int leastBricks(List<List<Integer>> wall) {
        Map<Long,Integer> map = new HashMap<>();

        long max = 0 ;

        for(List<Integer> w : wall){

            long sum = 0 ;

            for(int i = 0 ; i < w.size() - 1; i++){

                sum += w.get(i);

                map.put(sum , map.getOrDefault(sum , 0) + 1);

                max = Math.max(max , map.get(sum));
            }
        }
        return wall.size() - (int)max;
    }
}