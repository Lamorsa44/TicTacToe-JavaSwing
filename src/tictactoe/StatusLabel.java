package tictactoe;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class StatusLabel extends JLabel {
    private Status status;

    public StatusLabel() {
        setStatus(Status.NOT_STARTED);
        setName("LabelStatus");
        setBorder(new EmptyBorder(5, 5, 5, 5));
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
        setText(status.getLabelText());
    }

    public void setFormattedStatus(Status status, PlayerOption option, Player player) {
        this.status = status;
        setText(status.getFormattedLabelText(option, player));
    }
}
