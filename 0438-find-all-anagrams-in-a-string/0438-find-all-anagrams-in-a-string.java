class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        
        int [] f1 = new int [26] ;
        int [] f2 = new int [26] ;

        List<Integer> list = new ArrayList<>() ;
        if(s.length() < p.length()){
            return list ;
        }

        for(int i = 0 ; i < p.length() ; i++){
            f1[s.charAt(i) - 'a']++ ;
            f2[p.charAt(i) - 'a']++;
        }

        int j = 0 ;
        int k =  p.length() ;

        if(Arrays.equals(f1 , f2))

        list.add(j) ;

        while(k < s.length()){

            f1[s.charAt(j) - 'a']--;
            f1[s.charAt(k) - 'a']++;

            if(Arrays.equals(f1 , f2 )) 
            list.add(j + 1 ) ;

            j++;
            k++;

        }

        return list ;
    }
}