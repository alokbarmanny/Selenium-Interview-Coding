package interview_practice_java;

public class ReverseAString {
    public static void main(String[] args) {
        String str = "Selenium";
        StringBuilder sb = new StringBuilder();
        char[] chars = str.toCharArray();
        for (int i = chars.length - 1; i >= 0; i--) {
            System.out.println(chars[i]);
            sb.append(chars[i]);
        }
        System.out.println(sb.toString());
    }
}
