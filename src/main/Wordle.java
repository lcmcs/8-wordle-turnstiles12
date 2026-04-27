package src.main;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.*;

public class Wordle {
    public static boolean properName(String S) {
        return getMatcher("[A-Z][a-z]+", S);
    }
    
    public static boolean integer(String S) {
        return getMatcher("[+|-]?\\d*\\.?\\d*", S);
    }
    public static boolean ancestry(String S) {
        return getMatcher(".*[father|mother]", S);
    }
    public static boolean palindrome(String S) {
        String first = S.substring(0, S.length() / 2);
        String last;
        if (S.length() % 2 == 0)
            last = S.substring(S.length() / 2);
        else
            last = S.substring(S.length() / 2 + 1);
        StringBuilder lastReversed = new StringBuilder(last);
        last = lastReversed.reverse().toString();
        return getMatcher(first, last);
    }
    public static List<String> wordleMatches(List<List<WordleResponse>> list) {
        List<String> validWords = getFileContents();
        List<Character> invalidChars = new ArrayList<>();
        for (List<WordleResponse> words : list) {
            for (WordleResponse wr : words) {
                if (wr.getResp() == LetterResponse.WRONG_LETTER)
                    invalidChars.add(wr.getC());
            }
        }
        int i = 0;
        for (String s : validWords) {
            Pattern pattern = Pattern.compile(invalidChars.get(i++).toString());
            Matcher match = pattern.matcher(s);
            if (match.find())
                validWords.remove(s);
        }
        return validWords;
    }

    private static List<String> getFileContents() {
        List<String> listOfMatches = null;
        Path filePath = Paths.get("C:\\Users\\MKopp\\OneDrive\\Documents\\Touro\\MCON 364 - Data Structures\\8-wordle-turnstiles12\\src\\main\\valid-wordle-words.txt");
        try {
            listOfMatches = Files.readAllLines(filePath);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return listOfMatches;
    }
    private static boolean getMatcher(String p, String S) {
        Pattern pattern = Pattern.compile(p);
        Matcher matcher = pattern.matcher(S);
        if (matcher.matches())
            return true;
        return false;
    }

}