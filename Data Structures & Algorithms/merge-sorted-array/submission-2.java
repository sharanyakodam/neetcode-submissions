class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] b=new int[m+n];
        int j=0,k=0;
    
        int i=0;
        while(i<n&& j<m)
        {
            if(nums1[j]<nums2[i]){
                b[k]=nums1[j];
                j++;
                }
            else{
                b[k]=nums2[i];i++;
            }
            k++;

        }
        while(j<m){
            b[k]=nums1[j];j++;
            k++;
        }
          while(i < n) {
            b[k++] = nums2[i++];
        }
        for( i=0;i<nums1.length;i++){
            nums1[i]=b[i];
        }

    }
}