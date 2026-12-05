package org.example;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class AppStyle {

    public static final Color BLUE = new Color(41, 98, 255);
    public static final Color DARK_BLUE = new Color(25, 55, 120);
    public static final Color BACKGROUND = Color.WHITE;
    public static final Color LIGHT_BLUE = new Color(230, 240, 255);

    public static void styleButton(JButton button) {
        button.setBackground(BLUE);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);          // Mac-та көк фон көрінуі үшін
        button.setBorderPainted(false);
    }

    public static void styleTable(JTable table) {
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(28);
        table.setSelectionBackground(LIGHT_BLUE);
        table.setSelectionForeground(Color.BLACK);
        table.setGridColor(new Color(220, 225, 235));

        JTableHeader header = table.getTableHeader();
        header.setBackground(DARK_BLUE);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 13));
        header.setPreferredSize(new Dimension(100, 35));
    }

    public static void styleLabel(JLabel label) {
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(DARK_BLUE);
    }

    public static void styleInput(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(180, 30));
    }
}
