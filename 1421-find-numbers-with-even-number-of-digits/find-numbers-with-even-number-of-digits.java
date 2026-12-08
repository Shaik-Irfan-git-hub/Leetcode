class Solution {
    public int findNumbers(int[] nums) {
        int n=nums.length;
        int cnt=0;
        for(int num:nums){
            if((num>=10 && num<=99) || (num>=1000 && num<=9999) || num==100000){
                cnt++;
            }
        }
        return cnt;
    }
}