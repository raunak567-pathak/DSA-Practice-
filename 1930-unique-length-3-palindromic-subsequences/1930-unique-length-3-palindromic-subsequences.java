class Solution {
    public int countPalindromicSubsequence(String s) {
        
        int count = 0 ;

        Set<Character> set = new HashSet<>() ;

        for(char c : s.toCharArray()){

            if(set.contains(c))continue ;

            set.add(c);

            int left = s.indexOf(c);
            int right = s.lastIndexOf(c) ;

            if(left == -1 || left == right)continue ;

            Set<Character> list = new HashSet<>();
            
            for(int i = left + 1 ; i < right ; i++){

                list.add(s.charAt(i));
            }

            count += list.size();
        }
        return count ;
    }
}