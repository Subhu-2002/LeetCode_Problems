class Solution {
    public int maximumGap(int[] nums) {
        int diff = 0;
        int sortedArr[] = new int[nums.length];
        mergeSort(nums, 0, nums.length - 1);

        System.out.print(Arrays.toString(nums));

        for (int i = 1; i < nums.length; i++) {
            diff = Math.max(diff, nums[i] - nums[i - 1]);
        }

        return diff;
    }

    void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    void merge(int[] arr, int low, int mid, int high) {
        List<Integer> sortedArr = new ArrayList<>();
        int left = low;
        int right = mid+1;

        while(left <= mid && right <= high) {
            if(arr[left] < arr[right])
                sortedArr.add(arr[left++]);
            else
                sortedArr.add(arr[right++]);
        }

        while(left <= mid)
            sortedArr.add(arr[left++]);

        while(right <= high)
            sortedArr.add(arr[right++]);

        for(int num : sortedArr) {
            arr[low++] = num;
        }
    }

}