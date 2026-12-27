class Solution {
   public static void  swap(int arr[] , int i , int j){
        int temp = arr[i];
        arr[i]  = arr[j];
        arr[j] = temp;
    }
    public int findDuplicate(int[] nums) {
        int i=0;

        while(i<nums.length){
            int corInd = nums[i] -1;

            if( nums[i] != nums[corInd]){
                swap(nums , i , corInd);
            }
            else{
                if(i != corInd){
                    return nums[i];
                }
                i++;
            }
        }
        return -1;
    }
}