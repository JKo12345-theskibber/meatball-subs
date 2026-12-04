import java.util.Random;

public class GameState {
    private final Team home;
    private final Team away;
    private Team possession;

    private int quarter = 1;
    private int clockSeconds = 15 * 60;   // 15 minute quarters
    private int down = 1;
    private int yardsToGo = 10;
    private int fieldPosition = 25;       // yards from the offense's own end zone (0 to 100)

    public GameState(Team home, Team away) {
        this.home = home;
        this.away = away;
        this.possession = home;
    }

    // Step 2: one hardcoded play. Everything here gets replaced as the game grows.
    public void runPlay(Random random) {
        int yards = random.nextInt(9);    // 0 to 8 yards
        fieldPosition += yards;
        yardsToGo -= yards;
        clockSeconds -= 40;
        down++;
        // TODO (Step 3): if yardsToGo <= 0, reset to 1st & 10.
        // TODO (Step 3): if down > 4, turnover on downs.
    }

    public void printStatus() {
        int minutes = clockSeconds / 60;
        int seconds = clockSeconds % 60;
        System.out.printf("Q%d %d:%02d | %s %d - %s %d | %s & %d at %s%n",
                quarter, minutes, seconds,
                home.getName(), home.getScore(),
                away.getName(), away.getScore(),
                ordinal(down), yardsToGo, describeFieldPosition());
    }

    private String describeFieldPosition() {
        if (fieldPosition <= 50) return "own " + fieldPosition;
        return "opp " + (100 - fieldPosition);
    }

    private String ordinal(int n) {
        switch (n) {
            case 1: return "1st";
            case 2: return "2nd";
            case 3: return "3rd";
            default: return n + "th";
        }
    }
}
