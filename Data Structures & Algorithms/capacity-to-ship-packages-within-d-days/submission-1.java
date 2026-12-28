class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int l=Arrays.stream(weights).max().getAsInt();int sum=0;
        for(int i:weights){
            sum+=i;
        }int r=sum;sum=0;int mid;int count=0;
        int res=Integer.MAX_VALUE;
        while(l<=r){
            mid=l+(r-l)/2;
            sum=0; count=1;
            for(int w :weights){
                sum+=w;
                if(sum > mid) {
                    count++;sum=w;
                }
            }
            if(count<=days) 
            {
                res=Math.min(res,mid);
                r=mid-1;
            }
            else l=mid+1;

        }return res;
    }
}