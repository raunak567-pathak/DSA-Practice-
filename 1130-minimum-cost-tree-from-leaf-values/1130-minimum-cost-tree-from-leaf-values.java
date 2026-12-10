class Solution {
    public int mctFromLeafValues(int[] arr) {
        
        int count = 0 ;

        Stack<Integer> stack = new Stack<>() ;

        stack.push(Integer.MAX_VALUE) ;

        for(int num : arr){

            while(stack.peek() <= num){

                int res = stack.pop() ;

                count += res * Math.min(stack.peek() , num) ;
            }

            stack.push(num) ;
        }

        while(stack.size() > 2) {

            count += stack.pop() * stack.peek() ;
        }
        return count ;
    }
}