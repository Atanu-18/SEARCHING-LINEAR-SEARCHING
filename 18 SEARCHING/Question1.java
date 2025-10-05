// 1. Search in String

import java.util.Arrays;

public class Question1 {
    public static void main(String[] args) {
        String name = "Atanu";
        char target = 'n';
        System.out.println(search(name, target));


        System.out.println(Arrays.toString(name.toCharArray()));
    }

    public static boolean search(String str, char target){
        if (str.length() == 0) {
            return false;
        }

        for (int i = 0; i < str.length(); i++) {
            if (target == str.charAt(i)) {
                return true;
            }
        }

        return false;
    }
    public static boolean search2(String str, char target){
        if (str.length() == 0) {
            return false;
        }

        for (char ch : str.toCharArray()) {
            if (ch == target) {
                return true;
            }
        }

        return false;
    }
}
