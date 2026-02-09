export class Card {
    private question: string;
    private answer: string;
    private incorrectLastRound: boolean;

    constructor(question: string, answer: string) {
        this.question = question;
        this.answer = answer;
        this.incorrectLastRound = false;
    }

    checkAnswer(userAnswer: string): boolean {
        if (this.answer === userAnswer) {
            this.incorrectLastRound = false;
            return true;
        } else {
            this.incorrectLastRound = true;
            return false;
        }
    }

    // --- Getter ---
    getQuestion(): string {return this.question;}
    getAnswer(): string {return this.answer;}
    getIncorrectLastRound(): boolean {return this.incorrectLastRound;}
}
