class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        
        Arrays.sort(deck) ;

        Deque<Integer> q = new ArrayDeque<>() ;

        for(int i = deck.length - 1 ; i >= 0 ; i--){

            if(!q.isEmpty()){

                q.addFirst(q.removeLast());
            }

            q.addFirst(deck[i]);
        }

        int [] ans = new int [deck.length] ;
        int i = 0 ;
        for(int num : q){

            ans[i++] = num ;
        }
        return ans ;
    }
}