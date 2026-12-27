class Solution {
    public int searchInsert(int[] nums, int target) {
     int mid;
        int l=0,r=nums.length;
        while(l<r){
            mid=l+(r-l)/2;
          
             if(nums[mid]> target) r=mid;
            else l=mid+1;
        }
    return (l > 0 && nums[l - 1] == target) ? l - 1 : l;   
    }
}