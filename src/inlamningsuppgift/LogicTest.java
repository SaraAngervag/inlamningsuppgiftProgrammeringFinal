package inlamningsuppgift;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LogicTest {

    private Logic logic;

    @BeforeEach
    void setup() {
        logic = new Logic();
    }

    // Test 1: En bokstav → morse
    @Test
    void testSingleLetterToMorse() {
        assertEquals(".-", logic.textToMorse("A"));
    }

    // Test 2: Flera bokstäver → morse
    @Test
    void testWordToMorse() {
        assertEquals(".... . .---", logic.textToMorse("HEJ"));
    }

    // Test 3: Morse → text
    @Test
    void testMorseToText() {
        assertEquals("HEJ", logic.morseToText(".... . .---"));
    }

    // Test 4: Ogiltigt tecken i text
    @Test
    void testInvalidTextCharacter() {
        assertThrows(IllegalArgumentException.class, () -> {
            logic.textToMorse("HELLO1");
        });
    }

    // Test 5: Ogiltig morsekod
    @Test
    void testInvalidMorseCode() {
        assertThrows(IllegalArgumentException.class, () -> {
            logic.morseToText(".... . ....-");
        });
    }

    // Test 6: Tom sträng → morse
    @Test
    void testEmptyTextToMorse() {
        assertEquals("", logic.textToMorse(""));
    }

    // Test 7: Tom morsekod → text, tom input ger tom output.
    @Test
    void testEmptyMorseToText() {
        assertEquals("", logic.morseToText(""));
    }

    // Test 8: Små bokstäver → morse, .toUpperCase() fungerar korrekt.
    @Test
    void testLowercaseToMorse() {
        assertEquals(".... . .---", logic.textToMorse("hej"));
    }

    // Test 9: Längre ord
    @Test
    void testLongWordToMorse() {
        assertEquals(".... . .-.. .-.. --- .-- --- .-. .-.. -..",
                logic.textToMorse("HELLOWORLD"));
    }

    // Test 10: Mellanslag i text ignoreras
    @Test
    void testTextWithSpacesToMorse() {
        assertEquals(".... . .---", logic.textToMorse("H E J"));
    }

    // Test 11: Extra mellanslag i morse ignoreras
    @Test
    void testMorseWithExtraSpaces() {
        assertEquals("HEJ", logic.morseToText("....  .   .---"));
    }

    // Test 12: Null input text kastar IllegalArgumentException
    @Test
    void testNullTextToMorse() {
        assertThrows(IllegalArgumentException.class, () -> {
            logic.textToMorse(null);
        });
    }

    // Test 13: Null input morse kastar IllegalArgumentException
    @Test
    void testNullMorseToText() {
        assertThrows(IllegalArgumentException.class, () -> {
            logic.morseToText(null);
        });
    }
}
