class Solution {
    public int trap(int[] height) {
         int leftmax = height[0] , rightmax = height[height.length-1];
         int left[] = new int[height.length];
         int right[] = new int[height.length];
            int ans =0;
        for(int i=0;i<height.length;i++){
          leftmax = Math.max(leftmax , height[i]);
          left[i] = leftmax;
        }
        for(int i=height.length-1;i>=0;i--){
          rightmax = Math.max(rightmax , height[i]);
          right[i] = rightmax;
        }
        for(int i=0;i<height.length;i++){
            ans += Math.min(left[i],right[i])- height[i];
        }
        return ans;
    }
}