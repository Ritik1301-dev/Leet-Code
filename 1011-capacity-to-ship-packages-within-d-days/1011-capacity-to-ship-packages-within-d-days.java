class Solution {

     public  static boolean isValid(int arr[] , long mid , int k){
               long sum = 0;
               int count = 1;
               for(int i=0;i<arr.length;i++){
                   if(arr[i] + sum > mid){
                       count++;
                       sum = arr[i];
                   }else{
                       sum += arr[i];
                   }
               }
               return count <= k;
           }
    public int shipWithinDays(int[] weights, int days) {
        if(days>weights.length) return -1;
           
           long first = weights[0] , last = 0 , ans = -1;
           
           for(int i=0;i<weights.length;i++){
               first = Math.max( weights[i] , first);
               last += weights[i];
           }
           while(first <= last ){
               long mid = first + (last - first )/2;
               if(isValid(weights , mid , days)){
                   ans = mid;
                   last  = mid - 1;
               }else first = mid + 1;
           }
           return (int) ans;
    }
}