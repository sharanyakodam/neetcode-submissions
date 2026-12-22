class Solution {
    public int subarraySum(int[] nums, int k) {
        int n=nums.length;
        HashMap <Integer,Integer> s=new HashMap<>();
      
        int[] prefix= new int[n];
        prefix[0]=nums[0];
        for(int i=1;i<n;i++)
        {
            prefix[i]=prefix[i-1]+nums[i];
        }
        int c=0;
        s.put(0,1);
        for(int num:prefix ){
            
            int m=num-k ;
          
                c+=s.getOrDefault(m,0);
            s.put(num,s.getOrDefault(num,0)+1);
        }
    
    
        return c;
    }
}