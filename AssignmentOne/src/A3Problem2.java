
//Write a program that prompts the user to enter a string and then outputs the number of vowels and consonants in that string
void main() {
    Scanner scanner = new Scanner(System.in);
    IO.println("Enter the string: ");
    String text = scanner.nextLine();
    int vowel = 0;
    int consonant = 0;
    text = text.toLowerCase();

    for(int firstvalue =0; firstvalue<text.length();firstvalue++) {
        char ch = text.charAt(firstvalue);

        if (ch >= 'a' && ch <= 'z') {
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowel++;
            } else {
                consonant++;
            }
        }
    }
    IO.println("Number of vowel = " + vowel);
    IO.println("Number of consonant = " + consonant);
}