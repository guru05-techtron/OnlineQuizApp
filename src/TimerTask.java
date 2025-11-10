public class TimerTask implements Runnable {
    private int timeLimit;
    private boolean timeUp;
    private boolean stopped;
    private int remainingTime;
    
    // ANSI Color codes
    public static final String RESET = "\033[0m";
    public static final String RED = "\033[31m";
    public static final String YELLOW = "\033[33m";
    public static final String GREEN = "\033[32m";
    
    public TimerTask(int timeLimit) {
        this.timeLimit = timeLimit;
        this.timeUp = false;
        this.stopped = false;
        this.remainingTime = timeLimit;
    }
    
    @Override
    public void run() {
        for (int i = timeLimit; i > 0 && !stopped; i--) {
            remainingTime = i;
            displayTimer(i);
            
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                break;
            }
        }
        
        if (!stopped) {
            timeUp = true;
            System.out.print("\r" + RED + "⏰ TIME'S UP!" + RESET + "                    ");
        }
    }
    
    private void displayTimer(int seconds) {
        String color = GREEN;
        String warning = "";
        
        if (seconds <= 5) {
            color = RED;
            warning = " ⚠️ HURRY UP!";
        } else if (seconds <= 10) {
            color = YELLOW;
        }
        
        System.out.print("\r" + color + "⏱️  Time remaining: " + seconds + "s" + warning + RESET + "     ");
    }
    
    public boolean isTimeUp() {
        return timeUp;
    }
    
    public void stop() {
        stopped = true;
    }
    
    public int getRemainingTime() {
        return remainingTime;
    }
}
