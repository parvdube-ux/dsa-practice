
class SearchInRotatedSorted1 {
    public int search(int[] nums, int target) {
        int n = nums.length;

        // Step 1: Find pivot (smallest element index)
        int low = 0;
        int high = n - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] > nums[high]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        int pivot = low;

        // Step 2: Binary Search in first sorted half
        int ans = binarySearch(nums, target, 0, pivot - 1);

        if (ans != -1) {
            return ans;
        }

        // Step 3: Binary Search in second sorted half
        return binarySearch(nums, target, pivot, n - 1);
    }

    private int binarySearch(int[] nums, int target, int low, int high) {
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }
}
