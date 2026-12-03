class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int j=0;j<nums.length;j++){
            int hidden = target - nums[j];
            if(map.containsKey(hidden)){
                return new int[]{map.get(hidden),j};
            }
            map.put(nums[j],j);
        }
        return new int[]{};
    }
}