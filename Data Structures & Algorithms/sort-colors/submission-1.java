class Solution {

    public void sortColors(int[] nums) {
        int start = 0;
        int end = nums.length - 1;
        for(int i = 0; i < nums.length;i++){
            int num = nums[i];
            if(num == 0){
                start++;
            } else if (num == 2){
                end --;
            }
        }
        Arrays.fill(nums, 0, start, 0);
        Arrays.fill(nums, start, end + 1, 1);
        Arrays.fill(nums, end + 1, nums.length, 2);
    }
}