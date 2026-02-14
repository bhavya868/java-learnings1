class PalindromeCheck {
    public static boolean isPalindrome(String str) {
        int left = 0, right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}

public static boolean isPalindromeReverse(String str) {
    String reversed = new StringBuilder(str).reverse().tostring();
    return str.equals(reversed);
}