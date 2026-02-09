import { Card } from "./Card";
import { CardOrganizer } from "./CardOrganizer";

export class newRecentMistakesFirstSorter implements CardOrganizer {

    private correctAnswers: Card[] = [];
    private incorrectAnswers: Card[] = [];

    organize(cards: Card[]): Card[] {
        this.correctAnswers = [];
        this.incorrectAnswers = [];

        for (const card of cards) {
            if (card.getIncorrectLastRound()) {
                this.incorrectAnswers.push(card);
            } else {
                this.correctAnswers.push(card);
            }
        }

        return [...this.incorrectAnswers, ...this.correctAnswers];
    }
}
