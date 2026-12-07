class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r = matrix[0].length-1;
        int l = 0;
        int row = 0;
        while(row < matrix.length){
            if(matrix[row][r] == target){
                return true;
            }
            else if(matrix[row][r] < target){
                row++;
            }
            else{
                break;
            }
        }
        if(row >= matrix.length){
            return false;
        }
        while(l < r){
            int mid = l + (r-l) / 2;
            if(matrix[row][mid] == target){
                return true;
            }
            else if(matrix[row][mid] < target){
                l = mid + 1;
            }
            else if(matrix[row][mid] > target){
                r = mid;
            }
        }
        return false;

        
    }
}
