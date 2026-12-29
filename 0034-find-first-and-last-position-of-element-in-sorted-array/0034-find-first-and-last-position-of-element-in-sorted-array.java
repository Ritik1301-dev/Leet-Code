class Solution {

    public int BS(int arr[], int target, boolean isStarting) {

        int first = 0, last = arr.length - 1, ans = -1;

        while (first <= last) {

            int mid = first + (last - first) / 2;

            if (arr[mid] == target) {

                ans = mid;

                if (isStarting) {
                    last = mid - 1;
                } else {
                    first = mid + 1;
                }

            } else if (arr[mid] < target) {
                first = mid + 1;
            } else {
                last = mid - 1;
            }
        }

        return ans;
    }

    public int[] searchRange(int[] nums, int target) {

        int start = BS(nums, target, true);
        int end = BS(nums, target, false);

        return new int[]{start, end};
    }
}