class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        if(h< piles.length) return -1;int sum=0;
        int max=Arrays.stream(piles).max().getAsInt();
        if(h==piles.length) return Arrays.stream(piles).max().getAsInt();
       int k;int l=1,r=max;int hr=0;int res=Integer.MAX_VALUE;
       while(l<=r){
        k= l+(r-l)/2;
        hr=0;
        for(int i=0;i<piles.length;i++)
        {
            hr+=Math.ceil((double)piles[i]/k);
        }
        if(hr<=h) {
            res=Math.min(res,k);
            r=k-1;
        }
        else l=k+1;
       }
       return res;
    }
}
