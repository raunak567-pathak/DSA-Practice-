class Solution {
    public String reverseParentheses(String s) {
        
        int n = s.length() ;

        int [] pair = new int [n];

        Deque<Integer> list = new ArrayDeque<>() ;

        for(int i = 0 ; i < n ; i++){

            char c = s.charAt(i);

            if(c == '('){

                list.push(i);
            }else if( c == ')'){

                int idx = list.pop();
                pair[idx] = i ;
                pair[i] = idx ;
            }
        }

        StringBuilder res = new StringBuilder() ;

        int dirc = 1 ;

        for(int i = 0 ; i < n ; i += dirc){

            char c = s.charAt(i) ;

            if(c == '(' || c == ')'){

                i = pair[i] ;
                dirc = -dirc;
            }else{

                res.append(c);
            }
        }
        return res.toString();
    }
}