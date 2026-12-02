package Chapter01_Arrays_Strings;

public class URLify {

    private static void replaceSpaces(char[] str, int trueLength) {
        int spaceCount = 0, index, i = 0;

        for (i = 0; i < trueLength; i++) { //white space counting
            if (str[i] == ' ') {
                spaceCount++;
            }
        }

        index = trueLength + spaceCount * 2;
        if (trueLength < str.length) str[trueLength] = '\0';
        for (i = trueLength - 1; i >= 0; i--) {
            if (str[i] == ' ') {
                str[index - 1] = '0';
                str[index - 2] = '2';
                str[index - 3] = '%';
                index = index - 3;
            } else {
                str[index - 1] = str[i];
                index--;
            }
        }
    }

    private static int findLastCharacter(char[] str) {
        for (int i = str.length - 1; i >= 0; i--) {
            if (str[i] != ' ') {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        // Added 1 more trailing space (4 trailing spaces total for 2 internal spaces)
        String str = "i love programming    ";

        char[] arr = str.toCharArray();

        int trueLength = findLastCharacter(arr) + 1;
        replaceSpaces(arr, trueLength);
        System.out.println("\"" + new String(arr) + "\"");
    }
}