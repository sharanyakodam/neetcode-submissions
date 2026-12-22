class Solution {
    public int[] getConcatenation(int[] nums) {
       int i;int n= nums.length ;   
    
        int[] b = new int[2 * n];for(i=0;i<nums.length;i++)
        {
      b[i]=nums[i];
        }
        for(int j=0;j<n;j++){
            b[i]=nums[j];i++;
        }
     return  b;}
}