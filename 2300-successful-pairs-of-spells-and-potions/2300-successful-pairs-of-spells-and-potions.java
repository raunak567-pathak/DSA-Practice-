class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        
        int m = spells.length ;

        int n = potions.length ;

        int [] res = new int [m ];

        Arrays.sort(potions);

        for(int i = 0 ; i < m ; i++){

            long spell = spells[i] ;

            int left = 0 , right = n - 1;

            while(left <= right ){

                int mid = left + ((right - left) >> 1) ;

                if(spell * potions[mid] >= success){

                    right = mid - 1;
                }else{

                    left = mid + 1;
                }
            }
            res[i] = n - left ;
        }
        return res ;
    }
}