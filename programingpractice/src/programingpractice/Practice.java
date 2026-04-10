package programingpractice;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Practice {
    public static void main(String[] args) {

        String s = "Anish is my name";

        String rev = Arrays.stream(s.split(" "))
                           .map(word -> 
                               word.chars()                           // get IntStream of chars
                                   .mapToObj(c -> String.valueOf((char) c))           // convert int to Character
                                   .reduce("", (a, b) -> b + a))     // reverse each word
                           
                           .collect(Collectors.joining(" "));       // join words with space

        System.out.println(rev);
    }
}
