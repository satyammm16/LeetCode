class Solution {
    public int[] sortedSquares(int[] nums) {
        int left=0;
        int right=nums.length-1;
        int[] ans=new int[nums.length];
        int k=nums.length-1;
        while(left<=right){
            int a=nums[left]*nums[left];
            int b=nums[right]*nums[right];
            if(a>b){
                ans[k]=a;
                left++;
            }
            else{
                ans[k]=b;
                right--;
            }
            k--;
        }
        return ans;
    }
}