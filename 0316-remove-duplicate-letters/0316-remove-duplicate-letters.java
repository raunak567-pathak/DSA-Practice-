class Solution {
    public String removeDuplicateLetters(String s) {
        
        int [] count = new int [26] ;

        boolean [] ans = new boolean [26] ;

        for(char c  : s.toCharArray()){

            count[c - 'a']++;
        }

        Stack<Character> stack = new Stack<>() ;

        for(char c : s.toCharArray()){

            count[c - 'a']--;

            if(ans[c - 'a'])continue ;

            while(!stack.isEmpty() && stack.peek() > c && count[stack.peek() - 'a'] > 0 ){

                ans[stack.pop() - 'a'] = false ;

            }

            stack.push(c) ;

            ans[c - 'a'] = true ;
        }

        StringBuilder res = new StringBuilder() ;

        for(char c : stack)res.append(c) ;
        return res.toString() ;

    }
}