class Solution {
    static void swap(int arr[] , int i , int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public int firstMissingPositive(int[] nums) {
        int i=0;
        while(i<nums.length){

         int corInd = nums[i] - 1;

         if(nums[i] > 0 && nums[i]  <= nums.length && nums[i] != nums[corInd]){
            swap(nums , i , corInd);
         }else{
            i++;
         }
         
        }
        for(int j=0;j<nums.length;j++){
            if(j+1 != nums[j]) return j+1;
         }
        return nums.length+1;
    }
}