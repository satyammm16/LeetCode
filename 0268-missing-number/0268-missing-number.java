class Solution {
    public int missingNumber(int[] nums) {
        int sum=nums.length;
        int x=0;
        int total=(sum*(sum+1)/2);
        for(int i=0;i<nums.length;i++){
            x+=nums[i];
            
        }
        return total-x;
        
    }
}