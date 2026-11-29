class Solution {
    public int trap(int[] height) {
        int[] prefix = new int[height.length];
        int[] suffix = new int[height.length];
        int current = 0;
        for (int i = 0; i < height.length; i++){
            current = Math.max(current, height[i]);
            prefix[i] = current;
        }
        current = 0;
        for(int i = height.length-1; i >=0; i--){
            current = Math.max(current, height[i]);
            suffix[i] = current;
        } 
        int trapped = 0;
        for(int i = 0; i < height.length; i++){
            trapped += Math.min(prefix[i],suffix[i]) - height[i];
        }
        return trapped;
    }
}
