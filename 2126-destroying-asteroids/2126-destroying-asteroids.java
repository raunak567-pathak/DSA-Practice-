class Solution {
    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        

        Arrays.sort(asteroids) ;

        long max = mass ;

        for(int num : asteroids ){

            if(max < num ){

                return false ;
            }

            max += num ;
        }

        return true ;
    }
}