class Solution {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        
        int b1 = 0 ;
        int b2 = 0 ;
        int k = destination ;

        for(int i = 0 ; i < distance.length ; i++){

            if(start <= i && i < destination || start> i && i >= destination){

                b1 += distance[i];
            }else{
                b2 += distance[i];
            }
        }

        if(b1 > b2)return b2 ;
        return b1 ;
    }
}