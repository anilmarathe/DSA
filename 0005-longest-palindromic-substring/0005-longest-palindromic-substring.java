class Solution {
    public String longestPalindrome(String s) {

        String ans = "";

        for (int i = 0; i < s.length(); i++) {

            for (int j = i; j < s.length(); j++) {

                String temp = s.substring(i, j + 1);

                int left = 0;
                int right = temp.length() - 1;

                boolean palindrome = true;

                while (left < right) {

                    if (temp.charAt(left) != temp.charAt(right)) {
                        palindrome = false;
                        break;
                    }

                    left++;
                    right--;
                }

                if (palindrome && temp.length() > ans.length()) {
                    ans = temp;
                }
            }
        }

        return ans;
    }
}