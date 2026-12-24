class Solution {
    public boolean isValid(String s) {

        char[] arr = new char[s.length()];
        int top = -1;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                arr[++top] = ch;
            }
            else {
                if (top == -1) return false;

                char temp = arr[top--];

                if (ch == ')' && temp != '(') return false;
                if (ch == '}' && temp != '{') return false;
                if (ch == ']' && temp != '[') return false;
            }
        }

        return top == -1;
    }
}