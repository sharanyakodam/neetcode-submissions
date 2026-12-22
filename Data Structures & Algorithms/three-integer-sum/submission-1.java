class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
       // HashMap<Integer> s=new HashMap<>();
        // List<List<Integer>> r=new ArrayList<>();
        // for(int i=0;i<nums.length;i++){
        //     for(int j=i+1;j<nums.length;j++){
               
        //       for(int k=j+1;k<nums.length;k++){
        //              int sum=nums[i]+nums[j];
        //              if(sum+nums[k]==0) {
        //                 List<Integer> s=new ArrayList<>(Arrays.asList(nums[i],nums[j],nums[k]));
                      
        //               Collections.sort(s);
        //               if(!r.contains(s)) r.add(s);
        //         }}
        //     }
        // }
Arrays.sort(nums);

int l,r;
int n=nums.length;
List<List<Integer>> r1=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(i>0 &&nums[i]==nums[i-1]) continue;
            int num=nums[i];l=i+1;r=n-1;
            while(l<r){
                if(nums[l]+nums[r]+num==0){
                    List<Integer> s=new ArrayList<>(Arrays.asList(nums[i],nums[l],nums[r]));r1.add(s);
                    while(l<r && nums[l]==nums[l+1]) l++;

                      while(l<r && nums[r]==nums[r-1]) r--;
                      l++;r--;
                }
                else if(nums[l]+nums[r]+num<0){l++;

                }else{
                    r--;
                }
            }
        }

    return r1;

    }
}
