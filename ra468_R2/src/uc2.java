public class uc2 {
    public static void main(String[] args) {
        String a = "madam";
        boolean isPalindrome = true;
        int length = a.length();
        for (int i = 0; i < length / 2; i++) {
            char front = a.charAt(i);
            char back = a.charAt(length - 1 - i);
            if (front != back) {
                isPalindrome = false;
                break;
            }
        }
        displayResult(a, isPalindrome);
    }

    private static void displayResult(String word, boolean result) {
        if (result) {
            System.out.println("Success: '" + word + "' is a palindrome.");
        } else {
            System.out.println("Failure: '" + word + "' is NOT a palindrome.");
        }
    }
}