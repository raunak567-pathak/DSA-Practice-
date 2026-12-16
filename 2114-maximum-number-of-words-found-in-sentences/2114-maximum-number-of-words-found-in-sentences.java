class Solution {
    public int mostWordsFound(String[] sentences) {

     int count = 0 ;

     int n = sentences.length ;

     for(int i = 0 ; i < n ; i++)   {


        count = Math.max(count , (sentences[i].split(" ")).length ) ;
     }

     return count ;
    }
}