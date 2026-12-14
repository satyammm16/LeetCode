class Solution {
    public int majorityElement(int[] nums) {
        int max=0;
        int ans=0;
        for(int i=0;i<nums.length;i++){
            if(max==0){
                ans=nums[i];
            }
            if(nums[i]==ans){
                max++;
            }
            else{
                max--;
            }
        }
        return ans;
    }
}