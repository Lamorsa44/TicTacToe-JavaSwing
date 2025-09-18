package tictactoe;

public enum Status {
    NOT_STARTED("Game is not started"),
    PLAYING("The turn of %s Player (%s)"),
    DRAW("Draw"),
    WON("The %s Player (%s) wins");

    private final String labelText;

    Status(String labelText) {
        this.labelText = labelText;
    }

    public String getLabelText() {
        return labelText;
    }

    public String getFormattedLabelText(PlayerOption option, Player player) {
        return labelText.formatted(option.getPlayerMode(), player.getSymbol());
    }

    public boolean isWin() {
        return this == WON;
    }
}
