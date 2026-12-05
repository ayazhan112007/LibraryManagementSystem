package org.example;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );

                Controller controller = new Controller();
                Dashboard dashboard = new Dashboard(controller);

                dashboard.setVisible(true);

            } catch (Exception e) {
                e.printStackTrace();

                JOptionPane.showMessageDialog(
                        null,
                        "Бағдарламаны іске қосу кезінде қате пайда болды: "
                                + e.getMessage()
                );
            }
        });
    }
}