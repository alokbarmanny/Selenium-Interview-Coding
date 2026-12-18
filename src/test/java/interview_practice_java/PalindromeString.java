package interview_practice_java;

public class PalindromeString {
    public static void main(String[] args) {
        checkPalindromeStringUsingLoop();
        checkPalindromeStringUsingStringBuilder();
    }

    public static void checkPalindromeStringUsingLoop() {
        String str = "Madam";
        StringBuilder sb = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            sb.append(str.charAt(i));
        }
        if (str.equalsIgnoreCase(sb.toString())) {
            System.out.println(str + " is Palindrome word");
        }
    }

    public static void checkPalindromeStringUsingStringBuilder() {
        String str = "Noon";
        String reversed = new StringBuilder(str).reverse().toString();
        if (str.equalsIgnoreCase(reversed)) {
            System.out.println(str + " is a Palindrome word");
        } else {
            System.out.println(str + " is NOT a Palindrome word");
        }
    }
}
