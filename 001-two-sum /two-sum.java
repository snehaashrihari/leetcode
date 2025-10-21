class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> mapNum = new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            int current = nums[i];
            int complement = target-current;
            if (mapNum.containsKey(complement)){
                return new int[]{mapNum.get(complement), i}; 
            }
            mapNum.put(current, i);
        }
        return new int[]{};
    }
}