class Solution {
    public int finalValueAfterOperations(String[] operations) {
        
        int count = 0 ;

        for(String num : operations)count += (44 - num.charAt(1));
        return count ;
    }
}