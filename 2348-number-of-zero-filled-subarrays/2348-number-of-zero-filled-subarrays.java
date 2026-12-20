class Solution {
    public long zeroFilledSubarray(int[] nums) {
        long count = 0;
        long total = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                count++;
            } else {
                total += count * (count + 1) / 2;
                count = 0;
            }
        }

        //total += count * (count + 1) / 2;

        return total+count*(count+1)/2;
    }
}