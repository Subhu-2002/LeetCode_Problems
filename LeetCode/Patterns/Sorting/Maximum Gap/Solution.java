class Solution {
    public int maximumGap(int[] nums) {
        int max = 0;
        int diff = 0;
        for(int num : nums) 
            max = Math.max(max, num);

        List<Integer>[] bucket = new List[max + 1];
        for(int num : nums) {
            if(bucket[num] == null)
                bucket[num] = new ArrayList<>();
            bucket[num].add(num);
        }

        int ind = 0;
        for(int i=0; i<=max; i++) {
            if(bucket[i] != null) {
                for(int val : bucket[i]) 
                    nums[ind++] = val;
            }
        }

        for(int i=1; i<nums.length; i++) 
            diff = Math.max(diff, nums[i] - nums[i-1]);

        return diff;
    }
}