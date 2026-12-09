class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int[] freq = new int[101];
        int idx = 0;

        for(int num : nums){
            freq[num]++;
        }
        boolean allzero = false;
        while(!allzero){
            allzero = true;
            for(int i=1;i<freq.length;i++){
                if(freq[i] != 0){
                    ans[idx++] = i;
                    allzero = false;
                    freq[i]--;
                }
            }
        }
        return ans;

    }
}
