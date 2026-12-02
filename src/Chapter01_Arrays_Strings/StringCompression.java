package Chapter01_Arrays_Strings;

public class StringCompression {

        public static String compress(String str) {
            StringBuilder compressed = new StringBuilder();
            int countConsecutive = 0;

            for (int i = 0; i < str.length(); i++) {
                countConsecutive++;

                // If next character is different than current, or we reached the end, append
                if (i + 1 >= str.length() || str.charAt(i) != str.charAt(i + 1)) {
                    compressed.append(str.charAt(i));
                    compressed.append(countConsecutive);
                    countConsecutive = 0;
                }
            }

            return compressed.length() < str.length() ? compressed.toString() : str;
        }

        public static void main(String[] args) {
            System.out.println(compress("aabcccccaaa")); // a2b1c5a3
            System.out.println(compress("abcd"));        // abcd
            System.out.println(compress("aabb"));        // aabb
        }
    }
