class Solution {
    public int maximumGap(int[] nums) {
        int diff = 0;
        int sortedArr[] = new int[nums.length];
        mergeSort(nums, 0, nums.length-1, sortedArr);

        System.out.print(Arrays.toString(sortedArr));

        for(int i=1; i<nums.length; i++) {
            diff = Math.max(diff, sortedArr[i] - sortedArr[i-1]);
        }

        return diff;
    }

    void mergeSort(int []arr, int left, int right, int[] sortedArr) {
        if(left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid, sortedArr);
            mergeSort(arr, mid+1, right, sortedArr);
            merge(arr, left, mid, right, sortedArr);
        }
    }

    void merge(int[] arr, int left, int mid, int right, int[] sortedArr) {
        int temp = mid + 1;
        int ind = 0;

        while(left <= mid && temp <= right) {
            if(arr[left] < arr[right]) {
                sortedArr[ind++] = arr[left++];
            }else{
                sortedArr[ind++] = arr[temp++];
            }
        }

        while(left <= mid)
            sortedArr[ind++] = arr[left++];

        while(temp <= right)
            sortedArr[ind++] = arr[temp++];
    }
}