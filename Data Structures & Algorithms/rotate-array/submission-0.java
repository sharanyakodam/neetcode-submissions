class Solution {
    public void rotate(int[] nums, int k) {
        int l,r;int[] a=new int[nums.length];
       for(int i=0;i<nums.length;i++){
        a[i]=nums[i];
       }
        for(int i=0;i<k;i++){
       for( l=1;l<nums.length;l++){
              nums[l]=a[l-1];
            }
            nums[0]=a[nums.length-1];
            
            for(int j = 0; j < nums.length; j++) {
                a[j] = nums[j];
            }
        }
    }
}