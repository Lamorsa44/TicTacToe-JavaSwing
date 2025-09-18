package tictactoe;

import javax.swing.*;
import java.awt.*;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.IntStream;

public class Board extends JPanel {
    private final List<JButton> cells;
    private final StatusLabel statusLabel;
    private final ButtonStartReset buttonStartReset;
    private final ButtonPlayer buttonPlayer1;
    private final ButtonPlayer buttonPlayer2;
    private Player player;

    public Board(StatusLabel statusLabel, ButtonStartReset buttonStartReset,
                 ButtonPlayer buttonPlayer1, ButtonPlayer buttonPlayer2) {
        setLayout(new GridLayout(3, 3));
        this.statusLabel = statusLabel;
        this.buttonStartReset = buttonStartReset;
        this.player = Player.X;
        this.buttonPlayer1 = buttonPlayer1;
        this.buttonPlayer2 = buttonPlayer2;
        this.cells = prepareCells();
        getCells().forEach(b -> b.setFocusPainted(false));
        getCells().forEach(b -> b.setEnabled(false));

        getButtonStartReset().addActionListener(e -> {
            if (getStatusLabel().getStatus() == Status.NOT_STARTED) {
                startGame();
            } else {
                resetBoard();
            }
        });

        getCells().forEach(this::add);
    }

    public void setPlayerOptions(PlayerOption xPlayerOption, PlayerOption oPlayerOption) {
        buttonPlayer1.setOption(xPlayerOption);
        buttonPlayer2.setOption(oPlayerOption);
    }

    public void startGame() {
        getCells().forEach(b -> b.setEnabled(true));
        getButtonPlayer1().setEnabled(false);
        getButtonPlayer2().setEnabled(false);
        getStatusLabel().setFormattedStatus(Status.PLAYING,
                getPlayerOption(), getPlayer());
        getButtonStartReset().setText("Reset");
    }

    public void resetBoard() {
        getCells().forEach(b -> b.setText(" "));
        getCells().forEach(b -> b.setEnabled(false));
        getButtonPlayer1().setEnabled(true);
        getButtonPlayer2().setEnabled(true);
        setPlayer(Player.X);
        getStatusLabel().setStatus(Status.NOT_STARTED);
        getButtonStartReset().setText("Start");
    }

    private void fillCell(JButton cell) {
        if (!cell.getText().isBlank()) return;
        if (getStatusLabel().getStatus().isWin() ||
                getStatusLabel().getStatus() == Status.DRAW) return;

        cell.setText(getPlayer().getSymbol());
        cell.setEnabled(false);
        checkWin(cell);
        if (getStatusLabel().getStatus() == Status.PLAYING) {
            setPlayer(getPlayer().next());
            getStatusLabel().setFormattedStatus(Status.PLAYING,
                    getPlayerOption(), getPlayer());
            playerOptionMove();
        }
    }

    private void playerOptionMove() {
        switch (getPlayerOption()) {
            case HUMAN -> {}
            case ROBOT -> {
                List<JButton> list = getCells().stream()
                        .filter(b -> b.getText().isBlank())
                        .toList();
                var randomCell = list.get(ThreadLocalRandom.current()
                        .nextInt(list.size()));
                fillCell(randomCell);
            }
        }
    }

    private PlayerOption getPlayerOption() {
        return getPlayer().equals(buttonPlayer1.getPlayer()) ?
        buttonPlayer1.getOption() : buttonPlayer2.getOption();
    }

    private void checkWin(JButton cell) {
        String sym = getPlayer().getSymbol();
        int idx = getCells().indexOf(cell);

        if (isHorizontalWin(idx, sym) || isVerticalWin(idx, sym) || isDiagonalWin(sym)) {
            getStatusLabel().setFormattedStatus(Status.WON, getPlayerOption(), getPlayer());
            getCells().forEach(e -> e.setEnabled(false));
        } else if (isDraw()) {
            getStatusLabel().setStatus(Status.DRAW);
        }
    }

    private boolean isDraw() {
        return getCells().stream().map(JButton::getText).noneMatch(String::isBlank);
    }

    private boolean isHorizontalWin(int idx, String sym) {
        int rowStart = (idx / 3) * 3;
        return getCells().subList(rowStart, rowStart + 3).stream()
                .map(JButton::getText)
                .allMatch(sym::equals);
    }

    private boolean isVerticalWin(int idx, String sym) {
        int col = idx % 3;
        return IntStream.of(col, col + 3, col + 6)
                .mapToObj(i -> getCells().get(i).getText())
                .allMatch(sym::equals);
    }

    private boolean isDiagonalWin(String sym) {
        boolean mainDiag = IntStream.of(0, 4, 8)
                .mapToObj(i -> getCells().get(i).getText())
                .allMatch(sym::equals);
        boolean antiDiag = IntStream.of(2, 4, 6)
                .mapToObj(i -> getCells().get(i).getText())
                .allMatch(sym::equals);
        return mainDiag || antiDiag;
    }

    private List<JButton> prepareCells() {
        Comparator<JButton> compareLetter = Comparator
                .comparing(b -> b.getText().charAt(0));
        Comparator<JButton> compareDigit = Comparator
                .comparing(b -> b.getText().charAt(1));

        List<JButton> buttons = IntStream.rangeClosed('A', 'C')
                .mapToObj(c ->
                        IntStream.rangeClosed(1, 3)
                                .boxed()
                                .map(d -> concatLetterAndDigit(c, d))
                                .map(JButton::new)
                                .toList())
                .flatMap(Collection::stream)
                .sorted(compareDigit.reversed().thenComparing(compareLetter))
                .toList();

        buttons.forEach(b -> b.setName("Button" + b.getText()));
        buttons.forEach(b -> b.setText(" "));
        buttons.forEach(b -> b.addActionListener(e -> fillCell(b)));

        return buttons;
    }

    private String concatLetterAndDigit(int c, int d) {
        return Character.toString(c) + Integer.toString(d);
    }

    private List<JButton> getCells() {
        return List.copyOf(cells);
    }

    private Player getPlayer() {
        return player;
    }

    private StatusLabel getStatusLabel() {
        return statusLabel;
    }

    private void setPlayer(Player player) {
        this.player = player;
    }

    private ButtonStartReset getButtonStartReset() {
        return buttonStartReset;
    }

    public ButtonPlayer getButtonPlayer1() {
        return buttonPlayer1;
    }

    public ButtonPlayer getButtonPlayer2() {
        return buttonPlayer2;
    }
}