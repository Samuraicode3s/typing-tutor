package core;

public class TypingEngine {
    private String targetText = "";
    private int currentIndex = 0;
    private boolean hasError = false;
    private SessionStats stats;

    public TypingEngine() {
        this.stats = new SessionStats();
    }

    public void loadText(String text) {
        this.targetText = text.replace("\r\n", "\n");
        this.currentIndex = 0;
        this.hasError = false;
        this.stats = new SessionStats();
    }

    public void processType(char typedChar) {
        if (stats.isFinished() || targetText.isEmpty()) return;
        stats.start();

        char expected = targetText.charAt(currentIndex);

        if (hasError) {
            if (typedChar == '\b') {
                hasError = false;
            }
            return; 
        }

        if (typedChar == expected) {
            stats.registerCorrect();
            currentIndex++;
            if (currentIndex >= targetText.length()) {
                stats.stop();
                stats.saveStats();
            }
        } else if (typedChar != '\b' && typedChar != 65535) {
            stats.registerError();
            hasError = true;
        }
    }

    public void processBackspace() {
        if (hasError) {
            hasError = false;
        }
    }

    public String getTargetText() { return targetText; }
    public int getCurrentIndex() { return currentIndex; }
    public boolean isHasError() { return hasError; }
    public SessionStats getStats() { return stats; }
}