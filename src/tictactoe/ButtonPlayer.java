package tictactoe;

import javax.swing.*;

public class ButtonPlayer extends JButton {
    private static int counter = 0;
    private final Player player;
    private PlayerOption option;

    public ButtonPlayer(Player player, PlayerOption option) {
        setName("ButtonPlayer" + ++counter);
        setFocusPainted(false);
        this.player = player;
        this.option = option;
        displayButtonPlayer();
        addActionListener(e -> {
            setOption(getOption().next());
        });
    }

    private void displayButtonPlayer() {
        setText(option.getPlayerMode());
    }

    public Player getPlayer() {
        return player;
    }

    public PlayerOption getOption() {
        return option;
    }

    public void setOption(PlayerOption option) {
        this.option = option;
        displayButtonPlayer();
    }
}
