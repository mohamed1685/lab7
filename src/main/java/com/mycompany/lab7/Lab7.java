/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.lab7;

import com.mycompany.lab7.gui.LoginFrame;
import com.mycompany.lab7.handler.EmployeeHandler;
import javax.swing.UIManager;

/**
 *
 * @author mohamed-amr
 */
public class Lab7 {

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            ex.printStackTrace();
        }

        EmployeeHandler handler = new EmployeeHandler();
        java.awt.EventQueue.invokeLater(() -> new LoginFrame(handler).setVisible(true));
    }
}
