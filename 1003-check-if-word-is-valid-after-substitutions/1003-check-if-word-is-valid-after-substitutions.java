class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        for (char ch : s.toCharArray()) {
            if (ch == 'c' && st.size() >= 2) {
                char second = st.pop();
                char first = st.pop();

                if (first == 'a' && second == 'b') {
                    continue;
                }

                st.push(first);
                st.push(second);
                st.push(ch);
            } else {
                st.push(ch);
            }
        }

        return st.isEmpty();
    }
}