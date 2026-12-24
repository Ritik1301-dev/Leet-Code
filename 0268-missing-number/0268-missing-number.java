class Solution {
  static void swap( int arr[] , int i , int corInd){
        int temp = arr[i];
        arr[i] = arr[corInd];
        arr[corInd] = temp;
    }
    public int missingNumber(int[] nums) {
        int i=0;
        while(i<nums.length){
            if(nums[i]>=nums.length){
                i++;
                continue;
            }

            int corInd = nums[i];
            
            if(nums[i] != nums[corInd]){
                swap(nums, i , corInd);
            }else{
                i++;
            }
        }
        for(int j=0;j<nums.length;j++){
             if(j != nums[j]){
                return j;
             }
        }
        return nums.length;
    }
}