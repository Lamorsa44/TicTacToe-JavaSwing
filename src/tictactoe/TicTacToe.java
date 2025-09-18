package tictactoe;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Set;

import static tictactoe.PlayerOption.HUMAN;
import static tictactoe.PlayerOption.ROBOT;

public class TicTacToe extends JFrame {
    private final Board board;
    private final StatusLabel statusLabel;
    private final ButtonStartReset buttonStartReset;
    private final JMenuBar jMenuBar;

    public TicTacToe() {
        setTitle("Tic-Tac-Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 300);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        JPanel topPanel = new JPanel(new GridLayout(1, 3));
        ButtonPlayer buttonPlayer1 = new ButtonPlayer(Player.X, HUMAN);
        ButtonPlayer buttonPlayer2 = new ButtonPlayer(Player.O, HUMAN);
        statusLabel = new StatusLabel();
        buttonStartReset = new ButtonStartReset();
        board = new Board(statusLabel, buttonStartReset,
                buttonPlayer1, buttonPlayer2);
        jMenuBar = prepareGameMenuBar();

        setJMenuBar(jMenuBar);
        add(board, BorderLayout.CENTER);
        bottomPanel.add(statusLabel, BorderLayout.WEST);
        topPanel.add(buttonPlayer1);
        topPanel.add(buttonStartReset);
        topPanel.add(buttonPlayer2);
        add(bottomPanel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

        setVisible(true);
    }

    private JMenuBar prepareGameMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu gameMenu = new JMenu("Game");
        gameMenu.setName("MenuGame");

        List.of(getPlayerOptionItem(HUMAN, HUMAN), getPlayerOptionItem(HUMAN, ROBOT),
                getPlayerOptionItem(ROBOT, HUMAN), getPlayerOptionItem(ROBOT, ROBOT))
                .forEach(gameMenu::add);

        gameMenu.addSeparator();
        JMenuItem exitMenuItem = new JMenuItem("Exit");
        exitMenuItem.setName("MenuExit");
        exitMenuItem.addActionListener(e -> System.exit(0));
        gameMenu.add(exitMenuItem);

        menuBar.add(gameMenu);

        return menuBar;
    }

    private JMenuItem getPlayerOptionItem(PlayerOption xOption, PlayerOption oOption) {
        JMenuItem playerOptionItem = new JMenuItem(
                "%s vs %s".formatted(xOption.getPlayerMode(), oOption.getPlayerMode())
        );
        playerOptionItem.setName("Menu" + xOption.getPlayerMode() + oOption.getPlayerMode());
        playerOptionItem.addActionListener(e -> {
            getBoard().setPlayerOptions(xOption, oOption);
            getBoard().startGame();
        });

        return playerOptionItem;
    }

    public Board getBoard() {
        return board;
    }
}