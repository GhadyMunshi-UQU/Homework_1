import { Card } from "./Card";
import { CardOrganizer } from "./CardOrganizer";
import { newRecentMistakesFirstSorter } from "./newRecentMistakesFirstSorter";

const myCards: Card[] = [];
myCards.push(new Card("1 + 1 = ?", "2"));
myCards.push(new Card("2 + 2 = ?", "4"));
myCards.push(new Card("3 + 3 = ?", "6"));

for (const card of myCards) {
    const answer = prompt(card.getQuestion()) ?? "";
    card.checkAnswer(answer);
}

const sorter: CardOrganizer = new newRecentMistakesFirstSorter();
const sortedCards = sorter.organize(myCards);

console.log("\nNew order:");
for (const card of sortedCards) {
    console.log(card.getQuestion());
}
