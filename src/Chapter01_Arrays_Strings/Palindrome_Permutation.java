package Chapter01_Arrays_Strings;

public class Palindrome_Permutation {

    static boolean isPermutationOfPalindrome(String phrase){

        int [] table=new int[Character.getNumericValue('z')-Character.getNumericValue('a')+1];

        int oddCount=0;
        //pali="tact coa";
        for(char c: phrase.toCharArray()){
             int x=getCharNumber(c); //t-19, a-10 , c-13 ..
             if(x!=-1){
                 table[x]++; //table[19]=1, table[0]=1 , c =1, t=1
                 if (table[x]%2==1){
                     oddCount++; //1+1+1
                 }else {
                     oddCount--; //-1
                 }
             }
        }

        return oddCount<=1;
    }

//    static boolean checkMaxOneOdd(int[] table){
//
//        boolean foundOdd=false; // Shuru mein warning light OFF (false) hai
//
//        for (int count : table){
//            if(count%2==1){ // Jab koi ODD count mile tabhi andar aayega
//                if (foundOdd){ // Check karo: Kya warning light PEHLE SE ON (true) hai?
//                    return false; // Haan! Matlab yeh DOOSRA odd character hai -> Palindrome nahi ban sakta!
//                }
//                foundOdd =true; // Agar pehle se ON nahi thi, toh ab warning light ON (true) kar do (yeh PEHLA odd hai)
//            }
//        }
//   return true;
//    }

    //map each character to a number a- >0, b ->1, c->2, etc ...
    static int getCharNumber(Character c){
        int a=Character.getNumericValue('a');
        int z=Character.getNumericValue('z');

        int val=Character.getNumericValue(c);
        if(a<=val && val<=z){
            return val-a;
        }
        return -1;
    }


    //counting how many times a character is being is appears
//    static int [] buildCharFrequencyTable(String phrase){
//
//        int [] table=new int[Character.getNumericValue('z')-Character.getNumericValue('a')+1];// table[] arr length =26
//
//        for (char c : phrase.toCharArray()){
//            int x=getCharNumber(c);
//            if(x!=-1){
//                table[x]++;
//            }
//        }
//
//        return table;
//    }

    public static void main(String[] args) {

        String pali="tact coa";
        //String pali="Rats live on no evil star";
        System.out.println(isPermutationOfPalindrome(pali));
    }

}
