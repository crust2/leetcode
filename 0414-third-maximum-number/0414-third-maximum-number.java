class Solution {
    public int thirdMax(int[] nums) {
        int n = nums.length;
        for (int i=0;i<n;i++) {
            for (int j =i+1;j<n;j++) {
                if (nums[j]<nums[i]) {
                    int temp = nums[j];
                    nums[j] = nums[i];
                    nums[i] = temp;
                }
            }
        }
        int d = 1;
        for (int i=n-2; i>=0; i--) {
            if (nums[i]!=nums[i + 1]) {
                d++;
            }
            if (d==3) {
                return nums[i];
            }
        }
        return nums[n - 1];
    }
}
