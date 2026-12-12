class Solution {
    public long maxProduct(int[] nums) {
        long largest = 0, secLargest = 0;
        for(int num : nums){
            num = Math.abs(num);
            if(num > largest){
                secLargest = largest;
                largest = num;
            }
            else if(num > secLargest){
                secLargest = num;
            }
        }
        return largest*secLargest*100000;
    }
}
