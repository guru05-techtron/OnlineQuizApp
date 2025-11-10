import java.util.*;
import java.util.concurrent.*;

public class QuizApp {
    // ANSI Color codes for console formatting
    public static final String RESET = "\033[0m";
    public static final String RED = "\033[31m";
    public static final String GREEN = "\033[32m";
    public static final String YELLOW = "\033[33m";
    public static final String BLUE = "\033[34m";
    public static final String PURPLE = "\033[35m";
    public static final String CYAN = "\033[36m";
    public static final String WHITE = "\033[37m";
    public static final String BOLD = "\033[1m";
    public static final String CLEAR_SCREEN = "\033[2J\033[H";
    
    private Scanner scanner;
    private QuizManager quizManager;
    private int totalScore;
    private int questionsAnswered;
    
    public QuizApp() {
        scanner = new Scanner(System.in);
        quizManager = new QuizManager();
        totalScore = 0;
        questionsAnswered = 0;
    }
    
    public static void main(String[] args) {
        QuizApp app = new QuizApp();
        app.start();
    }
    
    public void start() {
        displayWelcomeScreen();
        
        while (true) {
            displayMainMenu();
            int choice = getUserChoice();
            
            switch (choice) {
                case 1:
                    selectTopicAndStartQuiz();
                    break;
                case 2:
                    displayInstructions();
                    break;
                case 3:
                    displayStatistics();
                    break;
                case 4:
                    displayExitMessage();
                    return;
                default:
                    System.out.println(RED + "Invalid choice! Please try again." + RESET);
                    waitForEnter();
            }
        }
    }
    
    private void displayWelcomeScreen() {
        System.out.print(CLEAR_SCREEN);
        System.out.println(CYAN + BOLD + "╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                                                          ║");
        System.out.println("║              🎯 ONLINE QUIZ APPLICATION 🎯                 ║");
        System.out.println("║                                                          ║");
        System.out.println("║                                                          ║");
        System.out.println("║            Test Your Knowledge & Learn More!             ║");
        System.out.println("║                                                          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝" + RESET);
        System.out.println();
        System.out.println(YELLOW + "Welcome to the Interactive Quiz Experience!" + RESET);
        System.out.println("Press Enter to continue...");
        scanner.nextLine();
    }
    
    private void displayMainMenu() {
        System.out.print(CLEAR_SCREEN);
        System.out.println(BLUE + BOLD + "═══════════════ MAIN MENU ═══════════════" + RESET);
        System.out.println();
        System.out.println(GREEN + "1. 🎮 Start Quiz" + RESET);
        System.out.println(YELLOW + "2. 📖 Instructions" + RESET);
        System.out.println(PURPLE + "3. 📊 Statistics" + RESET);
        System.out.println(RED + "4. 🚪 Exit" + RESET);
        System.out.println();
        System.out.print(CYAN + "Enter your choice (1-4): " + RESET);
    }
    
    private int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private void selectTopicAndStartQuiz() {
        System.out.print(CLEAR_SCREEN);
        System.out.println(BLUE + BOLD + "═══════════════ SELECT TOPIC ═══════════════" + RESET);
        System.out.println();
        
        String[] topics = quizManager.getAvailableTopics();
        for (int i = 0; i < topics.length; i++) {
            System.out.println(GREEN + (i + 1) + ". " + topics[i] + RESET);
        }
        System.out.println(RED + (topics.length + 1) + ". Back to Main Menu" + RESET);
        System.out.println();
        System.out.print(CYAN + "Select topic (1-" + (topics.length + 1) + "): " + RESET);
        
        int choice = getUserChoice();
        if (choice >= 1 && choice <= topics.length) {
            startQuiz(topics[choice - 1]);
        } else if (choice == topics.length + 1) {
            return;
        } else {
            System.out.println(RED + "Invalid choice!" + RESET);
            waitForEnter();
        }
    }
    
    private void startQuiz(String topic) {
        System.out.print(CLEAR_SCREEN);
        System.out.println(GREEN + BOLD + "Starting Quiz: " + topic + RESET);
        System.out.println(YELLOW + "Get ready! Each question has a 15-second time limit." + RESET);
        System.out.println(RED + "Warning: Last 5 seconds will be highlighted in red!" + RESET);
        System.out.println();
        System.out.println("Press Enter to begin...");
        scanner.nextLine();
        
        List<Question> questions = quizManager.getQuestionsByTopic(topic);
        int score = 0;
        int questionNumber = 1;
        
        for (Question question : questions) {
            boolean correct = askQuestion(question, questionNumber, questions.size());
            if (correct) {
                score++;
            }
            questionNumber++;
            questionsAnswered++;
        }
        
        totalScore += score;
        displayQuizResults(topic, score, questions.size());
    }
    
    private boolean askQuestion(Question question, int questionNum, int totalQuestions) {
        System.out.print(CLEAR_SCREEN);
        System.out.println(BLUE + BOLD + "Question " + questionNum + " of " + totalQuestions + RESET);
        System.out.println("═".repeat(50));
        System.out.println();
        System.out.println(WHITE + BOLD + question.getQuestion() + RESET);
        System.out.println();
        
        String[] options = question.getOptions();
        for (int i = 0; i < options.length; i++) {
            System.out.println(CYAN + (char)('A' + i) + ". " + options[i] + RESET);
        }
        System.out.println();
        
        // Start timer in separate thread
        TimerTask timerTask = new TimerTask(15);
        Thread timerThread = new Thread(timerTask);
        timerThread.start();
        
        System.out.print(GREEN + "Your answer (A-D): " + RESET);
        String answer = "";
        
        try {
            // Wait for user input with timeout
            answer = getTimedInput(timerTask);
        } catch (Exception e) {
            answer = "";
        }
        
        timerTask.stop();
        
        if (answer.isEmpty()) {
            System.out.println(RED + "\n⏰ Time's up! No answer recorded." + RESET);
            waitForEnter();
            return false;
        }
        
        char userAnswer = answer.toUpperCase().charAt(0);
        char correctAnswer = question.getCorrectAnswer();
        
        if (userAnswer == correctAnswer) {
            System.out.println(GREEN + BOLD + "\n✅ Correct! Well done!" + RESET);
            waitForEnter();
            return true;
        } else {
            System.out.println(RED + BOLD + "\n❌ Incorrect!" + RESET);
            System.out.println(YELLOW + "The correct answer was: " + correctAnswer + RESET);
            waitForEnter();
            return false;
        }
    }
    
    private String getTimedInput(TimerTask timer) {
        while (!timer.isTimeUp() && !scanner.hasNextLine()) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                break;
            }
        }
        
        if (timer.isTimeUp()) {
            return "";
        }
        
        return scanner.nextLine().trim();
    }
    
    private void displayQuizResults(String topic, int score, int totalQuestions) {
        System.out.print(CLEAR_SCREEN);
        System.out.println(PURPLE + BOLD + "═══════════════ QUIZ RESULTS ═══════════════" + RESET);
        System.out.println();
        System.out.println(CYAN + "Topic: " + topic + RESET);
        System.out.println(GREEN + "Score: " + score + "/" + totalQuestions + RESET);
        
        double percentage = (double) score / totalQuestions * 100;
        System.out.println(YELLOW + "Percentage: " + String.format("%.1f", percentage) + "%" + RESET);
        
        if (percentage >= 80) {
            System.out.println(GREEN + BOLD + "🏆 Excellent! Outstanding performance!" + RESET);
        } else if (percentage >= 60) {
            System.out.println(YELLOW + BOLD + "👍 Good job! Keep it up!" + RESET);
        } else {
            System.out.println(RED + BOLD + "📚 Keep studying! You can do better!" + RESET);
        }
        
        System.out.println();
        waitForEnter();
    }
    
    private void displayInstructions() {
        System.out.print(CLEAR_SCREEN);
        System.out.println(BLUE + BOLD + "═══════════════ INSTRUCTIONS ═══════════════" + RESET);
        System.out.println();
        System.out.println(WHITE + "📋 How to Play:" + RESET);
        System.out.println("• Select a topic from the available categories");
        System.out.println("• Answer multiple choice questions (A, B, C, or D)");
        System.out.println("• Each question has a 15-second time limit");
        System.out.println("• " + RED + "Last 5 seconds will be highlighted in red" + RESET);
        System.out.println("• Your score will be calculated at the end");
        System.out.println();
        System.out.println(YELLOW + "🎯 Tips:" + RESET);
        System.out.println("• Read questions carefully");
        System.out.println("• Think quickly but don't rush");
        System.out.println("• Practice regularly to improve your knowledge");
        System.out.println();
        waitForEnter();
    }
    
    private void displayStatistics() {
        System.out.print(CLEAR_SCREEN);
        System.out.println(PURPLE + BOLD + "═══════════════ STATISTICS ═══════════════" + RESET);
        System.out.println();
        System.out.println(CYAN + "Total Questions Answered: " + questionsAnswered + RESET);
        System.out.println(GREEN + "Total Score: " + totalScore + RESET);
        
        if (questionsAnswered > 0) {
            double avgPercentage = (double) totalScore / questionsAnswered * 100;
            System.out.println(YELLOW + "Average Percentage: " + String.format("%.1f", avgPercentage) + "%" + RESET);
        }
        
        System.out.println();
        waitForEnter();
    }
    
    private void displayExitMessage() {
        System.out.print(CLEAR_SCREEN);
        System.out.println(GREEN + BOLD + "Thank you for using the Online Quiz Application!" + RESET);
        System.out.println(CYAN + "Keep learning and growing! 🌟" + RESET);
        System.out.println();
    }
    
    private void waitForEnter() {
        System.out.println(CYAN + "\nPress Enter to continue..." + RESET);
        scanner.nextLine();
    }
}
