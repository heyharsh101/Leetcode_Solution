class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);

        int l = 0;
        int r =0;
        long res =0;
        long total =0;

        while(r < nums.length){
            total += nums[r];

            while(nums[r] * (r-l+1L) > total +k){
                total -= nums[l];
                l++;
            }

            res = Math.max(res, r-l+1L);
            r++;
        }
        return (int) res;
    }
}