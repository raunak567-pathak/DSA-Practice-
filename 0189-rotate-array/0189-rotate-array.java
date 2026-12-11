class Solution {
    public void rotate(int[] nums, int k) {
        
         if(nums == null || nums.length <= 1){

            return ;
         }

         int n = nums.length ;

         k  = k % n ;

         if(k < 0){

            k += n ;
         }

         if(k == 0){

            return ;
         }

         int [] temp = new int [k] ;

         for(int i = 0 ; i < k ; i++){

            temp[i] = nums[n - k + i ] ;
         }

         for(int i = n - k - 1 ; i >= 0 ; i--){

            nums[i + k] = nums[i];
         }

         for(int i = 0 ; i < k ; i++){

            nums[i] = temp[i] ;
         }
    }
}
// class Solution {
//     public void rotate(int[] nums, int k) {
        
//          if(k == 0){
//             return ;
//         }
        
//         if(nums == null || nums.length <= 1){
//             return ;
//         }
        
//         int n = nums.length ;
        
//         k = k % n ;
        
//         int [] temp = new int [k] ;
        
//         for(int i = 0 ; i < k ; i++){
            
//             temp[i] = nums[i];
//         }
        
//         for(int i = k ; i < n ; i++){
            
//             nums[i-k] = nums[i];
//         }
        
//         for(int i = n - k ; i < n ; i++){
            
//             nums[i] = temp[i - (n - k)];
//         }
//     }
// }