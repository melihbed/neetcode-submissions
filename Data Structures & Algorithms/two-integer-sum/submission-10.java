class Solution {
    public int[] twoSum(int[] nums, int target) {
        // use hash table to store all these values with the indices being keys
        // Create a hashmap storing key value pairs of nums (0: num[0], ..)
        HashMap<Integer, Integer> hashmapOfNums = new HashMap<>();
        // Filling in the hashmap by traversing the array
        for (int i=0; i<nums.length; i++) {
            hashmapOfNums.put(nums[i], i);
        }
        for (int i=0; i<nums.length; i++){
            int val = nums[i];
            int num2 = target - val;
            if (hashmapOfNums.containsKey(num2) && hashmapOfNums.get(num2) != i){

                return new int[]{i, hashmapOfNums.get(num2)};
            }
        }
        return new int[]{};

    }
}
