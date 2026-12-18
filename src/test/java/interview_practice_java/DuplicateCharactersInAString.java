package interview_practice_java;

import java.util.LinkedHashMap;
import java.util.Map;

public class DuplicateCharactersInAString {
    public static void main(String[] args) {
        // findDuplicateCharactersInSimpleString("Selenium");
        // findDuplicateCharactersInLongString("Selenium Webdriver");
        findDuplicateCharactersInStringUsingLinkedHashMap("Selenium Webdriver");
    }

    public static void findDuplicateCharactersInSimpleString(String str) {
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    System.out.println(str.charAt(i) + " is duplicate character");
                }
            }
        }
    }

    public static void findDuplicateCharactersInLongString(String str) {
        char[] chars = str.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '0' || chars[i] == ' ')
                continue; // Skip already-counted or spaces

            int count = 1;
            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    count++;
                    chars[j] = '0'; // Mark duplicate as visited
                }
            }
            if (count > 1) {
                System.out.println(chars[i] + " is duplicate character (count: " + count + ")");
            }
        }
    }

    public static void findDuplicateCharactersInStringUsingLinkedHashMap(String str) {
        Map<Character, Integer> hm = new LinkedHashMap<>();
        for (char ch : str.toCharArray()) {
            if (ch != ' ') {
                hm.put(ch, hm.getOrDefault(ch, 0) + 1);
            }
        }
        for (char c : hm.keySet()) {
            if (hm.get(c) > 1) {
                System.out.println(c + " = " + hm.get(c));
            }
        }
    }
}
