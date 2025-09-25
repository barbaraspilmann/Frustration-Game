package board.players;

public class Player {
    private final String color;
    private final int[] path;
    private int position; // Index into path array
    private int tailLength;
    private int turns;

    // ANSI colors
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String BLUE = "\u001B[34m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String CYAN = "\u001B[36m";
    private static final String MAGENTA = "\u001B[35m";

    public Player(String color, int[] path) {
        this.color = color;
        this.path = path;
        this.position = -1; // HOME
        this.tailLength = path.length - path.length / 7 * 6; // Calculate tail length based on path length
        this.turns = 0;
    }

    public String getColor() {
        return color;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int stepIndex) {
        this.position = stepIndex;
    }

    public int getStepIndex() {
        return position;
    }

    public boolean isInTail() {
        return position >= getTailStartIndex();
    }

    public int getTailStartIndex() {
        return path.length - tailLength;
    }

    public int getMaxStepIndex() {
        return path.length - 1;
    }

    public int getBoardPosition() {
        if (position == -1) return -1; // HOME
        if (position >= 0 && position < path.length) return path[position];
        return -2; // Invalid
    }

    public int getPositionFromStep(int stepIndex) {
        if (stepIndex == -1) return -1; // HOME
        if (stepIndex >= 0 && stepIndex < path.length) return path[stepIndex];
        return -2; // Invalid
    }

    public boolean isAtEnd() {
        return position == getMaxStepIndex();
    }

    public boolean isHome() {
        return position == -1;
    }

    public void moveToStepIndex(int stepIndex) {
        this.position = stepIndex;
    }

    public String getColorizedName() {
        return getAnsiColor() + color.toUpperCase() + RESET;
    }

    public int getTurns() {
        return turns;
    }

    public void incrementTurn() {
        turns++;
    }
    
    public void decrementTurn() {
        if (turns > 0) {
            turns--;
        }
    }

    private String getAnsiColor() {
        return switch (color.toLowerCase()) {
            case "red" -> RED;
            case "blue" -> BLUE;
            case "green" -> GREEN;
            case "yellow" -> YELLOW;
            case "cyan" -> CYAN;
            case "magenta" -> MAGENTA;
            default -> "";
        };
    }

    @Override
    public String toString() {
        if (isHome()) return getColorizedName() + " at HOME";
        if (isAtEnd()) return getColorizedName() + " at END";
        if (isInTail()) {
            int tailPos = position - getTailStartIndex() + 1;
            return getColorizedName() + " in TAIL (Position " + tailPos + ")";
        }
        return getColorizedName() + " at Position " + path[position];
    }
}
