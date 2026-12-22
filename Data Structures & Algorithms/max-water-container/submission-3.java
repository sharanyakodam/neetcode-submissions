class Solution {
    public int maxArea(int[] heights) {
        int n=heights.length;int max=0;int value;
        // for(int i=0;i<n;i++){
        //     for(int j=i+1;j<n;j++){
        //         int index=j-i;
        //         int  min =Math.min(heights[i],heights[j]);
        //        value=min*index;
        //        if(max<value) max=value;
        //     }
        // }
        // return max;
       // HashMap<Integer,Integer> new s=new HashMap<>();
       int l=0,r=n-1;int area=0;
       while(l<r){
         area=Math.max(Math.min(heights[l],heights[r])*(r-l),area);
        if(heights[l]<heights[r]) l++;
        else r--;
       }
       return area;
    }
}
