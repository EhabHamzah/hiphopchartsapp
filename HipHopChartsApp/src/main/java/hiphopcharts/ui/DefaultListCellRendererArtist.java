package hiphopcharts.ui;

import hiphopcharts.model.Artist;
import javax.swing.*;
import java.awt.*;

public class DefaultListCellRendererArtist extends DefaultListCellRenderer {
    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index,
            boolean isSelected, boolean cellHasFocus) {
        super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
        if (value instanceof Artist) {
            setText(((Artist) value).getArtistName());
        }
        return this;
    }
}