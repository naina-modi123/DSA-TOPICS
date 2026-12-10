class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = operations.length;
        for(int i=n-1;i>=0;i--){
            map.put(operations[i][0], map.getOrDefault(operations[i][1], operations[i][1]));
        }
        for(int i=0;i < nums.length;i++){
            nums[i] = map.getOrDefault(nums[i], nums[i]);
        }
        return nums;
    }
}
