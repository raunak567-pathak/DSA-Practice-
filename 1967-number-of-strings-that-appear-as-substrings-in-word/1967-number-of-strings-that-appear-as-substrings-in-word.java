class Solution {
    public int numOfStrings(String[] patterns, String word) {
        
        int count = 0 ;

        for(String num : patterns){

            if(word.contains(num)){

                count++;
            }
        }
        return count ;
    }
}