class Solution {
    public boolean search(int[] nums, int target) {
        int l=0,r=nums.length-1;int mid;
        while(l<=r){
            mid=l+(r-l)/2;
            if(nums[mid]==target) return true;
             if(nums[l]==nums[mid] && nums[mid]== nums[r] )  
            {l++;r--;}
            else if(nums[mid]>=nums[l]) {
                if(nums[l]<= target && nums[mid]>target )  r=mid-1;
                else l=mid+1;
            }
            else
            {
               if (nums[mid]< target && target <=nums[r] ) l=mid+1;
                else r=mid-1;
            }
        }
           return false;
    }
}