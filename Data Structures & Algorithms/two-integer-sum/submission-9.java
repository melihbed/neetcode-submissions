class Solution {
    public int[] twoSum(int[] nums, int target) {
        // [1, 2, 3, 4], target = 3
        // nums[0] + nums[1] => 3, i=0, j=1

        for (int i=0; i < nums.length - 1; i++){
            for (int j = i+1; j < nums.length; j++){
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        } 
        return new int[]{};

    }
}
