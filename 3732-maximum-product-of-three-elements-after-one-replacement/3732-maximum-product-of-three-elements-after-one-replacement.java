class Solution {
    public long maxProduct(int[] nums) {
        int[] a = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            a[i] = Math.abs(nums[i]);
        }
        Arrays.sort(a);
        long ans = (long)((long)a[a.length-1]*(long)a[a.length-2]);
        ans = (ans*(long)(1e5));
        return ans;
    }
}