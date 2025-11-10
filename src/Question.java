public class Question {
    private String question;
    private String[] options;
    private char correctAnswer;
    private String topic;
    
    public Question(String question, String[] options, char correctAnswer, String topic) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.topic = topic;
    }
    
    public String getQuestion() {
        return question;
    }
    
    public String[] getOptions() {
        return options;
    }
    
    public char getCorrectAnswer() {
        return correctAnswer;
    }
    
    public String getTopic() {
        return topic;
    }
}
