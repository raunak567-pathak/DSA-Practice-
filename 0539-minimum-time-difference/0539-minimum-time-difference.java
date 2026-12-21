class Solution {
    public int findMinDifference(List<String> timePoints) {
        
        int n = timePoints.size() ;

        int [] min = new int [n] ;

        int i = 0 ;

        for(String c : timePoints ){

            int hour = Integer.parseInt(c.substring(0 , 2 )) ;
            int minn = Integer.parseInt(c.substring(3)) ;

            min[i++] = hour * 60 + minn ;
        }

        Arrays.sort(min ) ;

        int diff = Integer.MAX_VALUE ;

        for(int j = 1 ; j < min.length ; j++){

            diff = Math.min(diff , min[j] - min[j-1]) ;


        }

        int curr = (1440 - min[min.length-1]) + min[0] ;

        diff = Math.min(diff , curr )  ;

        return diff ;
    }
}