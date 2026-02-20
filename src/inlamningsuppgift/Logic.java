package inlamningsuppgift;

import java.util.HashMap;

public class Logic {

    private HashMap<Character, String> charToMorse;
    private HashMap<String, Character> morseToChar;

    public Logic() {
        charToMorse = new HashMap<>();
        morseToChar = new HashMap<>();
        initMaps();
    }

    private void initMaps() {
        add('A', ".-");
        add('B', "-...");
        add('C', "-.-.");
        add('D', "-..");
        add('E', ".");
        add('F', "..-.");
        add('G', "--.");
        add('H', "....");
        add('I', "..");
        add('J', ".---");
        add('K', "-.-");
        add('L', ".-..");
        add('M', "--");
        add('N', "-.");
        add('O', "---");
        add('P', ".--.");
        add('Q', "--.-");
        add('R', ".-.");
        add('S', "...");
        add('T', "-");
        add('U', "..-");
        add('V', "...-");
        add('W', ".--");
        add('X', "-..-");
        add('Y', "-.--");
        add('Z', "--..");
    }

    private void add(char c, String morse) {
        charToMorse.put(c, morse);
        morseToChar.put(morse, c);
    }

    public String textToMorse(String text) {

        if (text == null) {
            throw new IllegalArgumentException("Ingen text angavs. Du måste ange en text att konvertera.");
        }

        StringBuilder result = new StringBuilder();
        text = text.toUpperCase();

        for (char c : text.toCharArray()) {
            if (c == ' ') continue;

            if (!charToMorse.containsKey(c)) {
                throw new IllegalArgumentException("Ogiltigt tecken: " + c);
            }
            if (!result.isEmpty()) {
                result.append(" ");
            }

            result.append(charToMorse.get(c));
        }

        return result.toString();
    }


    public String morseToText(String morse) {
        if (morse == null) {
            throw new IllegalArgumentException("Ingen morsekod angavs. Du måste ange morsekod att konvertera.");
        }

        morse = morse.trim();

        if (morse.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        String[] parts = morse.split("\\s+");

        for (String p : parts) {
            if (!morseToChar.containsKey(p)) {
                throw new IllegalArgumentException("Ogiltig morsekod: " + p);
            }
            result.append(morseToChar.get(p));
        }
        return result.toString();
    }
}
