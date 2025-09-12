package moe.scar;


import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("deck link:");
        String deckLink = sc.nextLine();
        DeckList myDeck = new DeckList(deckLink, "mtgo");
        myDeck.getList();
    }

    public static DeckList getDeck(String deckLink) {
        DeckList deck = new DeckList(deckLink, "mtgo");
        deck.getList();
        return deck;
    }

    public static String[] loadDeck() {
        File decklistDir = new File("/decklists");
        File[] deckFiles = decklistDir.listFiles();
        for (File file : deckFiles) {
            System.out.println(file.getName());
        }
//        Deck deck = new deck();
        return new  String[0];
    }
}