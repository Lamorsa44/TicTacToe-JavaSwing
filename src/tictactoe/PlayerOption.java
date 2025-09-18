package tictactoe;

public enum PlayerOption {
    HUMAN("Human"),
    ROBOT("Robot");

    private final String playerMode;

    PlayerOption(String playerMode) {
        this.playerMode = playerMode;
    }

    public String getPlayerMode() {
        return playerMode;
    }

    public PlayerOption next() {
        return this == HUMAN ? ROBOT : HUMAN;
    }
}
