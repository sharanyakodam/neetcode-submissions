class Solution {
    public int splitArray(int[] nums, int k) {
        int l=Arrays.stream(nums).max().getAsInt();
        int sum=0,ans=Integer.MAX_VALUE;
        for(int i:nums){
            sum+=i;
        }int r=sum;int mid;int count=1;
        while(l<=r){
            mid=l+(r-l)/2;
            sum=0;count=1;
            for(int i:nums){
                sum+=i;
                if(sum>mid){
                    count++;
                    sum=i;
                }
            }
            if(count<=k) 
            {
                ans=Math.min(ans,mid);
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }return ans;
    }
}