class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> indices = new Stack<>();
        int[] result = new int[temperatures.length];

        for(int i = 0; i < temperatures.length; i++){
            while(!indices.isEmpty() && temperatures[indices.peek()] < temperatures[i]){
                int j = indices.pop();
                result[j] = i - j;

            }
            indices.push(i);

        }
        return result;
    }
}
