class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        
        if(hand.length % groupSize != 0)return false ;

        PriorityQueue<Integer> q = new PriorityQueue<>() ;

        for(int num : hand){

            q.offer(num);
        }

        while(!q.isEmpty()){

            int curr = q.poll();

            for(int i = 1 ; i < groupSize ; i++){

                if(!q.remove(curr + i ))return false ;
            }
        }
        return true ;
    }
}