class Solution {
    public int maxSubArray(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        
        
        int max=Integer.MIN_VALUE;
        int i=0;
        
        int cur_sum=0;
        while(i<n){
            cur_sum=Math.max(nums[i],cur_sum+nums[i]);
            max=Math.max(max,cur_sum);
            i++;
        }
        
        return max;

    }
}