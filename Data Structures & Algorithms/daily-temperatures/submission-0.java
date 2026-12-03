class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<>();
        Stack<Integer> indices = new Stack<>();
        int[] result = new int[temperatures.length];

        for(int i = 0; i < temperatures.length; i++){
            while(!stack.isEmpty() && stack.peek() < temperatures[i]){
                stack.pop();
                int j = indices.pop();
                result[j] = i - j;

            }
            stack.push(temperatures[i]);
            indices.push(i);

        }
        return result;
    }
}
