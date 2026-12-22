class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] n= new int[ nums.length];int  p=1;
        for( int i =0;i<nums.length;i++){

n[i]= p;
        p*=nums[i];
    
} p=1;
for( int i=nums.length-1;i>=0;i--)
      {
n[i]=n[i]*p;
p=p*nums[i];
      }  
   return n; }
}  
