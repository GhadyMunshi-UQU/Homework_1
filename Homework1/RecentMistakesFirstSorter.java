import java.util.ArrayList;
import java.util.List;

public class RecentMistakesFirstSorter implements CardOrganizer {

    private List<Card> correctAnswers = new ArrayList<>();
    private List<Card> incorrectAnswers = new ArrayList<>();

    public List<Card> organize(List<Card> cards) {
        correctAnswers.clear();
        incorrectAnswers.clear();

        for (Card card : cards) {
            if (card.getIncorrectLastRound()) {
                incorrectAnswers.add(card);
            } else {
                correctAnswers.add(card);
            }
        }

        List<Card> sortedCards = new ArrayList<>();
        sortedCards.addAll(incorrectAnswers);
        sortedCards.addAll(correctAnswers);

        return sortedCards;
    }
}
