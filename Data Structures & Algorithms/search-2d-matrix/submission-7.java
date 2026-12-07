class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r = matrix[0].length-1;
        int l = 0;
        int top = 0;
        int bot = matrix.length-1;
        while(top <= bot){
            int row = (top + bot) / 2;
            if(matrix[row][r] < target){
                top = row + 1;
            }
            else if(matrix[row][0] > target){
                bot = row - 1;
            }
            else{
                break;
            }
        }
        if(!(top <= bot)){
            return false;
        }
        int row = (top + bot) / 2;
        while(l <= r){
            int mid = (r+l) / 2;
            if(matrix[row][mid] == target){
                return true;
            }
            else if(matrix[row][mid] < target){
                l = mid + 1;
            }
            else if(matrix[row][mid] > target){
                r = mid - 1;
            }
        }
        return false;

        
    }
}
