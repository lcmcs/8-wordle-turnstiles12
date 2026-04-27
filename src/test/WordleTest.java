package src.test;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.*;

import src.main.LetterResponse;
import src.main.Wordle;
import src.main.WordleResponse;

public class WordleTest {
    @Test
    public void testProperName() {
        Assertions.assertTrue(Wordle.properName("Wrod"));
        Assertions.assertTrue(!Wordle.properName("erod"));
        Assertions.assertTrue(!Wordle.properName("John5"));
        Assertions.assertTrue(!Wordle.properName(null));
    }
    @Test
    public void testInteger() {
        Assertions.assertTrue(Wordle.integer("234"));
        Assertions.assertTrue(!Wordle.integer("23y"));
        Assertions.assertTrue(!Wordle.integer("0123"));
        Assertions.assertTrue(Wordle.integer("23.45"));
    }
    @Test
    public void testAncestory() {
        Assertions.assertTrue(Wordle.ancestry("great-great-grandfather"));
        Assertions.assertTrue(!Wordle.ancestry("mommy"));
    }
    @Test
    public void testPalidrome() {
        Assertions.assertTrue(Wordle.palindrome("asdfggfdsa"));
        Assertions.assertTrue(Wordle.palindrome("lkjkl"));
        Assertions.assertTrue(!Wordle.palindrome("hello"));
    }
    @Test
    public void testMatches() {
        List<List<WordleResponse>> superList = new ArrayList<>();
        List<WordleResponse> list = new ArrayList<>();
        list.add(new WordleResponse('C', 0, LetterResponse.CORRECT_LOCATION));
        list.add(new WordleResponse('H', 1, LetterResponse.WRONG_LETTER));
        list.add(new WordleResponse('A', 2, LetterResponse.WRONG_LETTER));
        list.add(new WordleResponse('L', 3, LetterResponse.WRONG_LETTER));
        list.add(new WordleResponse('K', 4, LetterResponse.WRONG_LETTER));
        superList.add(list);
        List<String> matches = Wordle.wordleMatches(superList);
        Assertions.assertTrue(!matches.contains("adieu"));
    }
}
