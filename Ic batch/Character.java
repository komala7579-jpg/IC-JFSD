import java.util.Scanner;
class Character {
    public static void main(String[] args) {

        char vowels[] = {'A', 'E', 'I', 'O', 'U', 'a', 'e', 'i', 'o', 'u'};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character:");
        char c = sc.next().charAt(0);
         boolean isVowel = false;
        for (char v : vowels) {
            if (v == c) {
                isVowel = true;
                break;
            }
        }

        if (isVowel) {
            System.out.println("Vowel");
        } else {
            System.out.println("Consonant");
        }


    }
}