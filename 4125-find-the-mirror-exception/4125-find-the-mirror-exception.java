class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }
        for(int i = 0; i < nums.length; i++){
            int r = 0;
            for(int j = nums[i]; j > 0; j = j/10){
                r = r*10 + j%10;
            }
            if(!set.contains(r))
            return nums[i];
        }
        return -1;
    }
}