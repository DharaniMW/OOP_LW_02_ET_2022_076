package LW_02;

import java.util.StringTokenizer;

public class Q5 {
    public static void main(String[] args) {
        String sentence = "A man, a plan, a canal, Panama!";

        StringTokenizer tokenizer = new StringTokenizer(sentence, " ,!?.;:");
        StringBuilder cleanText = new StringBuilder();

        while (tokenizer.hasMoreTokens()) {
            String word = tokenizer.nextToken().toLowerCase();
            cleanText.append(word);
        }
        String original = cleanText.toString();
        String reversed = new StringBuilder(original).reverse().toString();

        System.out.println("Original sentence: " +sentence);
        System.out.println("Clean Text: "+original);
        System.out.println("Reversed text: " +reversed);

        if (original.equals(reversed)) {
            System.out.println("The sentence IS a palindrome.");
        }
        else {
            System.out.println("The sentence IS NOT a palindrome.");
        }
    }
}
