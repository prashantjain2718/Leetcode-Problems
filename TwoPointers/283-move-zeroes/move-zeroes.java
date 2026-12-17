class Solution {
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        int p = 0, q;
        while(p < n && nums[p] != 0) {
            p++;
        }
        if (p == n) return;
        q = p;
        while (q < n) {
            if(nums[q]!=0){
                nums[p] = nums[q];
                nums[q] =  0;
                p++;
            }
            q++;
        }
        return;
    }
}