class Solution {
    public int longestConsecutive(int[] nums) {
        int[] s=new int[nums.length];int max=1,c=1;
        Arrays.sort(nums);
        Set <Integer> n=new HashSet<>();
                if(nums.length==0) return 0;
        for(int i=0;i<nums.length;i++){
            
            n.add(nums[i]);
            
            
        }
            
            for(int j=0;j<nums.length;j++){
                if(!n.contains(nums[j]-1)){
                    c=1;
                while(n.contains(nums[j]+c)){
              
                    c++;
                }
                

             }
            
            if(max<c) max=c;
            }
    return max;
    }
}
