class Solution {
    public int maxSumDistinctTriplet(int[] x, int[] y) {
        
        int n = x.length ;
        Map<Integer,Integer> map = new HashMap<>() ;

        for(int i = 0 ; i < n ; i++){

            int x1 = x[i];
            int y1 = y[i];

            map.put(x1 , Math.max(map.getOrDefault(x1 , 0) ,  y1 ))  ;
        }

        List<Integer> list = new ArrayList<>(map.values()) ;

        if(list.size() < 3)return -1;

        list.sort(Collections.reverseOrder());

        return list.get(0) + list.get(1) + list.get(2) ;
    }
}