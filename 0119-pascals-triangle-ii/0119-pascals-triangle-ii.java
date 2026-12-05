class Solution {
    public List<Integer> getRow(int rowIndex) {
        
        if(rowIndex == 0)return Arrays.asList(1) ;

        List<Integer> list = new ArrayList<>(Arrays.asList(1)) ;

        List<Integer> res = getRow(rowIndex - 1 ) ;

        for(int i = 1 ; i < rowIndex ; i++){

            list.add(res.get(i - 1 ) + res.get(i))  ;
        }
        list.add(1) ;
        return list  ;
    }
}