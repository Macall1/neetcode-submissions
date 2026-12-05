class Solution {
    public int search(int[] nums, int target) {
        int index = nums.length / 2;
        int length = nums.length;
        HashSet<Integer> seen = new HashSet<>();
        while(index  >= 0 && index < nums.length){
            if(nums[index] == target){
                return index;
            }
            if(seen.contains(index)){
                return -1;
            }
            seen.add(index);
            if(nums[index] > target){
                length = index;
                index = index/2;

            }
            else if(nums[index] < target){
                index = index + (length - index)/2;
            }
        }
        return -1;
    }
}
