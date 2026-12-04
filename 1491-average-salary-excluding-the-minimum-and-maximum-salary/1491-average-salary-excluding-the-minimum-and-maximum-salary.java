class Solution {
    public double average(int[] salary) {
        

        double max = salary[0] ;
        double min = salary[0] ;
        double total = 0 ;
        int n = salary.length ;

        for(int i = 0 ; i < n ; i++){

            if(salary[i] < min){

                min = salary[i] ;
            }

            if(salary[i] > max){

                max = salary[i] ;
            }

            total += salary[i] ;
        }

        total = (total - max - min ) / (n - 2 ) ;

        return total  ; 
    }
}