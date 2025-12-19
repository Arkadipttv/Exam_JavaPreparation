// import java.util.*;


public class prog05_replaceVowel {
    public static void main(String[] args)
    {
        String s = "DELHI IS NATIONAL CAPITAL";
        System.out.println(s);
        System.out.println(s.replaceAll("[AEIOU]", "*"));
    }
}
