class Solution {
    static void swap( int arr[] , int i , int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int i=0;
        while(i<nums.length){
            int coInd = nums[i] - 1;

            if(nums[i] != nums[coInd]){
                swap(nums , i , coInd);
            }else{
                i++;
            }
        }
        List<Integer> ans = new ArrayList<>();

    for(int j=0;j<nums.length;j++){
        if(nums[j] != j+1){
            ans.add(j+1);
        }
        }
        return ans;
    }
}