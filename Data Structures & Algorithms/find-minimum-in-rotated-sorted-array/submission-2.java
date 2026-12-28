class Solution {
    public int findMin(int[] nums) {
        int l=0,r=nums.length-1;
int mid;
        while(l<r){
            mid=l+(r-l)/2;
            if(nums[mid]>nums[r]) l=mid+1;
            else r=mid;

        } 
        int min=Integer.MAX_VALUE;
        for(int i=l;i<=r;i++){
            min=Math.min(min,nums[i]);
        }
        return nums[l];
    }
}
