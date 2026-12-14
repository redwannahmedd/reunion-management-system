package com.reunion.main;

import com.reunion.ui.MainFrame;
import javax.swing.UIManager;
import javax.swing.SwingUtilities;

public class ReunionManagementSystemApp {
    public static void main(String[] args) {
        // Set System Look and Feel for native OS appearance
        try { 
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); 
        } catch (Exception e) { 
            e.printStackTrace(); 
        }

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}