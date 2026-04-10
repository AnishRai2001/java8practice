package java8Practice;

public class CountVowel {
    public static void main(String[] args) {
        String s = "Anish";
        String vowel = "aeiouAEIOU";

        s.chars()
         .filter(e -> vowel.indexOf(e) != -1)
         .mapToObj(e -> (char) e)
         .forEach(System.out::println);
    }
}
