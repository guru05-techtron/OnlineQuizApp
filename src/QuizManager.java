import java.util.*;

public class QuizManager {
    private Map<String, List<Question>> questionBank;
    
    public QuizManager() {
        questionBank = new HashMap<>();
        initializeQuestions();
    }
    
    private void initializeQuestions() {
        // General Knowledge Questions
        List<Question> generalKnowledge = new ArrayList<>();
        generalKnowledge.add(new Question(
            "What is the capital of France?",
            new String[]{"London", "Berlin", "Paris", "Madrid"},
            'C', "General Knowledge"
        ));
        generalKnowledge.add(new Question(
            "Which planet is known as the Red Planet?",
            new String[]{"Venus", "Mars", "Jupiter", "Saturn"},
            'B', "General Knowledge"
        ));
        generalKnowledge.add(new Question(
            "What is the largest ocean on Earth?",
            new String[]{"Atlantic", "Indian", "Arctic", "Pacific"},
            'D', "General Knowledge"
        ));
        generalKnowledge.add(new Question(
            "Who painted the Mona Lisa?",
            new String[]{"Vincent van Gogh", "Leonardo da Vinci", "Pablo Picasso", "Michelangelo"},
            'B', "General Knowledge"
        ));
        generalKnowledge.add(new Question(
            "What is the smallest country in the world?",
            new String[]{"Monaco", "Vatican City", "San Marino", "Liechtenstein"},
            'B', "General Knowledge"
        ));
        
        // Politics Questions
        List<Question> politics = new ArrayList<>();
        politics.add(new Question(
            "How many members are there in the United Nations Security Council?",
            new String[]{"10", "12", "15", "20"},
            'C', "Politics"
        ));
        politics.add(new Question(
            "What does 'NATO' stand for?",
            new String[]{"North Atlantic Treaty Organization", "National Atlantic Trade Organization", "North American Treaty Organization", "National Atlantic Treaty Office"},
            'A', "Politics"
        ));
        politics.add(new Question(
            "Which country has the oldest written constitution still in use?",
            new String[]{"United Kingdom", "United States", "France", "Germany"},
            'B', "Politics"
        ));
        politics.add(new Question(
            "What is the term length for a U.S. Senator?",
            new String[]{"2 years", "4 years", "6 years", "8 years"},
            'C', "Politics"
        ));
        politics.add(new Question(
            "Which international organization was established first?",
            new String[]{"United Nations", "World Bank", "International Red Cross", "World Health Organization"},
            'C', "Politics"
        ));
        
        // Science Questions
        List<Question> science = new ArrayList<>();
        science.add(new Question(
            "What is the chemical symbol for gold?",
            new String[]{"Go", "Gd", "Au", "Ag"},
            'C', "Science"
        ));
        science.add(new Question(
            "How many bones are there in an adult human body?",
            new String[]{"206", "208", "210", "212"},
            'A', "Science"
        ));
        science.add(new Question(
            "What is the speed of light in vacuum?",
            new String[]{"299,792,458 m/s", "300,000,000 m/s", "299,000,000 m/s", "301,000,000 m/s"},
            'A', "Science"
        ));
        science.add(new Question(
            "Which gas makes up approximately 78% of Earth's atmosphere?",
            new String[]{"Oxygen", "Carbon Dioxide", "Nitrogen", "Argon"},
            'C', "Science"
        ));
        science.add(new Question(
            "What is the hardest natural substance on Earth?",
            new String[]{"Gold", "Iron", "Diamond", "Platinum"},
            'C', "Science"
        ));
        
        // History Questions
        List<Question> history = new ArrayList<>();
        history.add(new Question(
            "In which year did World War II end?",
            new String[]{"1944", "1945", "1946", "1947"},
            'B', "History"
        ));
        history.add(new Question(
            "Who was the first person to walk on the moon?",
            new String[]{"Buzz Aldrin", "Neil Armstrong", "John Glenn", "Alan Shepard"},
            'B', "History"
        ));
        history.add(new Question(
            "Which ancient wonder of the world was located in Alexandria?",
            new String[]{"Hanging Gardens", "Colossus of Rhodes", "Lighthouse of Alexandria", "Temple of Artemis"},
            'C', "History"
        ));
        history.add(new Question(
            "The Berlin Wall fell in which year?",
            new String[]{"1987", "1988", "1989", "1990"},
            'C', "History"
        ));
        history.add(new Question(
            "Which empire was ruled by Julius Caesar?",
            new String[]{"Greek Empire", "Roman Empire", "Byzantine Empire", "Persian Empire"},
            'B', "History"
        ));
        
        // Sports Questions
        List<Question> sports = new ArrayList<>();
        sports.add(new Question(
            "How many players are on a basketball team on the court at one time?",
            new String[]{"4", "5", "6", "7"},
            'B', "Sports"
        ));
        sports.add(new Question(
            "Which country has won the most FIFA World Cups?",
            new String[]{"Germany", "Argentina", "Brazil", "Italy"},
            'C', "Sports"
        ));
        sports.add(new Question(
            "In which sport would you perform a slam dunk?",
            new String[]{"Volleyball", "Tennis", "Basketball", "Baseball"},
            'C', "Sports"
        ));
        sports.add(new Question(
            "How often are the Summer Olympic Games held?",
            new String[]{"Every 2 years", "Every 3 years", "Every 4 years", "Every 5 years"},
            'C', "Sports"
        ));
        sports.add(new Question(
            "What is the maximum score possible in ten-pin bowling?",
            new String[]{"200", "250", "300", "350"},
            'C', "Sports"
        ));
        
        questionBank.put("General Knowledge", generalKnowledge);
        questionBank.put("Politics", politics);
        questionBank.put("Science", science);
        questionBank.put("History", history);
        questionBank.put("Sports", sports);
    }
    
    public String[] getAvailableTopics() {
        return questionBank.keySet().toArray(new String[0]);
    }
    
    public List<Question> getQuestionsByTopic(String topic) {
        return questionBank.getOrDefault(topic, new ArrayList<>());
    }
}
