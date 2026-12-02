package Chapter01_Arrays_Strings;

public class OneAway {

static boolean isoneEditAway(String first, String second){

    if (Math.abs(first.length() - second.length()) > 1) {
            return false;
        }
// Identify the shorter and longer strings
    String s1 = first.length() < second.length() ? first : second;
    String s2 = first.length() < second.length() ? second : first;

    int index1 = 0; // Pointer for shorter string (s1)
    int index2 = 0; // Pointer for longer string (s2)
    boolean foundDifference = false;

    while (index2 < s2.length() && index1 < s1.length()) {
        if (s1.charAt(index1) != s2.charAt(index2)) {
            // Ensure this is the first difference found
                if (foundDifference) {
                return false;
              }
               foundDifference = true;

            // If strings are the same length (Replacement case), move shorter pointer too
              if (s1.length() == s2.length()) {
                index1++;
                }


        } else {
            // Characters match, move shorter string's pointer
            index1++;
        }
        // Always move longer string's pointer
        index2++;
    }
    return true;
}

    public static void main(String[] args) {

        System.out.println(isoneEditAway("paleb", "ple")); // false (2 edits needed)
        System.out.println(isoneEditAway("pale", "ple"));   // true  (1 removal)
        System.out.println(isoneEditAway("pales", "pale")); // true  (1 removal)
        System.out.println(isoneEditAway("pale", "bale"));  // true  (1 replacement)
        System.out.println(isoneEditAway("pale", "bake"));  // false (2 replacements)

    }
}
