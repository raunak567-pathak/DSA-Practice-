class Solution {
    public String removeDuplicates(String s, int k) {
        
        Stack<Character> stack = new Stack<>() ;
        Stack<Integer> res = new Stack<>() ;

        for(char c : s.toCharArray()){

            if(!stack.isEmpty() && stack.peek() == c){

                int count = res.pop() ;

                res.push(count + 1 ) ;
                stack.push(c);
            }else{

                stack.push(c) ;
                res.push(1);
            }

            if(res.peek() == k){

                for(int i = 0 ; i < k ; i++){

                    stack.pop();
                }
                res.pop();
            }
        }
        StringBuilder sb = new StringBuilder() ;

        while(!stack.isEmpty()){

            sb.append(stack.pop());
        }

        return sb.reverse().toString();
    }
}