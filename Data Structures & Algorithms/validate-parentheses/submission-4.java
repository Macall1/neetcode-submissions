class Solution {
    public boolean isValid(String s) {
        Stack<Character> heap = new Stack<>();
        HashMap<Character, Character> map = new HashMap<>();
        map.put(')','(');
        map.put(']', '[');
        map.put('}', '{');

        for(int i = 0; i < s.length(); i++){
            if(map.containsKey(s.charAt(i))){
                if(!heap.isEmpty() && heap.peek() == map.get(s.charAt(i))){
                    heap.pop();
                }
                else{
                    return false;
                }
            }
            else{
                heap.push(s.charAt(i));
            }
        }
        return heap.isEmpty();
    }
}
