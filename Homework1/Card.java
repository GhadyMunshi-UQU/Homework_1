public class Card {

    private String question;
    private String answer;
    private boolean incorrectLastRound;

    public Card(String question, String answer) {
        this.question = question;
        this.answer = answer;
        this.incorrectLastRound = false;
    }

    public boolean checkAnswer(String userAnswer) {
        if (answer.equals(userAnswer)) {
            incorrectLastRound = false;
            return true;
        } else {
            incorrectLastRound = true;
            return false;
        }
    }


    //--- Getter ---
    public String getQuestion() { return question; }
    public String getAnswer() { return answer; }
    public boolean getIncorrectLastRound() { return incorrectLastRound;}

}
