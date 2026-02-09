import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public class main {

    public static void main(String[] args) {

        List<Card> myCards = new ArrayList<>();
        myCards.add(new Card("1 + 1 = ?", "2"));
        myCards.add(new Card("2 + 2 = ?", "4"));
        myCards.add(new Card("3 + 3 = ?", "6"));

        Scanner keyboard = new Scanner(System.in);

        for (Card card : myCards) {
            System.out.println(card.getQuestion());
            String answer = keyboard.nextLine();
            card.checkAnswer(answer);
        }

        CardOrganizer sorter = new RecentMistakesFirstSorter();
        myCards = sorter.organize(myCards);

        System.out.println("\nNew order:");
        for (Card card : myCards) {
            System.out.println(card.getQuestion());
        }
    }
}
