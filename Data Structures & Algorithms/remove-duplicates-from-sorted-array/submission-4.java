class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer> s=new HashSet<>();int count=0;
        for(int i=0;i<nums.length;i++){

            if(s.add(nums[i])) count++;
        }int k=0;
        for(int i:s){
            nums[k]=i;k++;
        }
        Arrays.sort(nums,0,count);
 return count; }
}