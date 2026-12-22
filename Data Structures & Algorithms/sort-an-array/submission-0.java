class Solution {
    public int[] sortArray(int[] nums) {
        mergesort(nums,0,nums.length-1);
         return  nums;
    }
        public static void mergesort( int [] nums , int low,int high)
{if(low<high){
    int mid= ( low+ high)/2;
    mergesort( nums,low,mid);
    mergesort(nums,mid+1,high);
    merge(nums,low,mid,high);}
}
private static void merge(int[] nums, int low, int mid, int high) {
            int[] temp = new int[high - low + 1];
                    int left = low;      // Pointer for left half
                            int right = mid + 1; // Pointer for right half
                                    int k = 0;           // Pointer for temp array

                                            // Pick the smaller element from left or right half
                                                    while (left <= mid && right <= high) {
                                                                if (nums[left] <= nums[right]) {
                                                                                temp[k++] = nums[left++];
                                                                                            } else {
                                                                                                            temp[k++] = nums[right++];
                                                                                                                        }
                                                                                                                                }                                                                                                  // Copy any remaining elements from the left half 
                                                                                                                        while (left <= mid) {
                                                                                                                                                            temp[k++] = nums[left++];
                                                            }

                                                                                                                                                                            // Copy any remaining elements from the right half
                                                                                                                                                                                    while (right <= high) {
                                                                                                                                                                                                temp[k++] = nums[right++];
                                                                                                                                                                                                        }

                                                                                                                                                                                                                // Copy sorted elements back into the original array
                                                                                                                                                                                                                        for (int i = 0; i < temp.length; i++) {
                                                                                                                                                                                                                                    nums[low + i] = temp[i];
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                }

}





    
