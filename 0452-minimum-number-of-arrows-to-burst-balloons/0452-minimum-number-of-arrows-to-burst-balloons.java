class Solution {
    public int findMinArrowShots(int[][] points) {
        
        Arrays));

        int count = 1 ;
        int j = 0 ;

        for(int i = 1 ; i < points.length ; i++){

            if(points[i][0] > points[i][1]){

                count++;

                j = i ;
            }
        }
        return count ;
    }
}