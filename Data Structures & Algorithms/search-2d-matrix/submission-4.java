class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l=0; int r=matrix[0].length-1;int row=matrix.length;
        while(l<row && r>=0){
            
            if(matrix[l][r]>target) r--;
            else if (matrix[l][r]<target) l++;
            else return true;
        }
        return false;
    }
}
