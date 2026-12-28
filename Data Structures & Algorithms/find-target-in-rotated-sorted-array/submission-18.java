class Solution {
    public int search(int[] nums, int target) {
        int l=0,r=nums.length-1;int mid;if(l==r && nums[l]==target) return l;
        while(l<r){
            mid=l+(r-l)/2;
            if(nums[mid]==target) return mid;
            if(nums[mid]>nums[r]) l=mid+1;
            else r=mid;
        }
        int index=l;l=0;r=nums.length-1;
        // if(nums[index]<=target && nums[r] >= target) {
        //     for(int i=index;i<=r;i++){
        //         if(nums[i]==target) return i;
        //     }
        // }
        // else{
        //      for(int i=0;i<=index;i++){
        //         if(nums[i]==target) return i;
        //     }
        // }
        if(nums[index]<=target && nums[r] >= target){
            l=index;r=nums.length;
        }
        else{
            l=0;r=index;
        }
         while(l<=r){
            mid=l+(r-l)/2;
            if(nums[mid]==target) return mid;
            if(nums[mid]<target) l=mid+1;
            else r=mid-1;
        }
       return -1;
    }
}
