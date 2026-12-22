
class Solution {
    public int lengthLongestPath(String input) {

        String[] arr = input.split("\n");

        Stack<Integer> stack = new Stack<>();

        int max = 0;

        for (String s : arr) {

            int depth = 0;

           
            while (s.charAt(depth) == '\t') {
                depth++;
            }

            
            while (stack.size() > depth) {
                stack.pop();
            }

          
            int len = s.length() - depth;

            if (depth > 0) {
                len += stack.peek() + 1;
            }

          
             
                stack.push(len);
                if(s.contains(".")){
            max=Math.max(max,len);}
        }

        return max;
    }
}