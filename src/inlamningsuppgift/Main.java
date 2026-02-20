package inlamningsuppgift;

import java.util.Scanner;

public class Main {
    static void main() {

        Scanner scan = new Scanner(System.in);
        Logic logic = new Logic();

        System.out.println("1 = Text till morse");
        System.out.println("2 = Morse till text");
        System.out.println("Välj: ");

        String inputChoice = scan.nextLine().trim();

        if (!inputChoice.equals("1") && !inputChoice.equals("2")) {
            System.out.println("Fel: Du måste ange siffran 1 eller 2.");
            return;
        }

        int choice = Integer.parseInt(inputChoice);

        if (choice == 1) {
            System.out.println("Ange text: ");
            String input = scan.nextLine();
            try {
                System.out.println("Morse: " + logic.textToMorse(input));
            } catch (IllegalArgumentException e) {
                System.out.println("Fel: " + e.getMessage());
            }

        } else { // choice == 2
            System.out.println("Ange morsekod: ");
            String input = scan.nextLine();
            try {
                System.out.println("Text: " + logic.morseToText(input));
            } catch (IllegalArgumentException e) {
                System.out.println("Fel: " + e.getMessage());
            }
        }
    }
}