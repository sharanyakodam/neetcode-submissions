class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int count=Integer.MAX_VALUE;
        int value=0;int l=0;
        for(int i=0;i<nums.length;i++){
             value+=nums[i];
          //  for(int j=i;j<nums.length;j++){
            while( value >= target ){
                
               
                 count=Math.min(count,i-l+1);
                 value-=nums[l];
                 l++;
                }

            
        }
        return  count == Integer.MAX_VALUE ? 0: count;
    }
}