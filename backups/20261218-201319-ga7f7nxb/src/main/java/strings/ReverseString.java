package strings;

public class ReverseString {

    public static String reverse(String input) {
        if (input == null || input.length() <= 1) {
            return input;
        }

        char[] chars = input.toCharArray();

        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }

        return new String(chars);
    }
}