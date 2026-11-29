/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.lab7.gui;

import com.mycompany.lab7.handler.EmployeeHandler;
import com.mycompany.lab7.handler.EmployeeHandler;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author LOQ
 */
public class MainFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainFrame.class.getName());
    private EmployeeHandler handler;
    private DepartmentPanel departmentPanel;
    private EmployeePanel employeePanel;
    private JLabel lblWelcome;
    private JButton btnLogout;

    public MainFrame() {
        initComponents();
        setupDashboardHeader();
    }

    public MainFrame(EmployeeHandler handler) {
        this.handler = handler;
        initComponents();
        setupDashboardHeader();
        setupTabs();
    }
    
    private void setupDashboardHeader() {
        JPanel topBar = new JPanel(new BorderLayout());
        lblWelcome = new JLabel("Welcome, Admin");

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> {
            new LoginFrame(handler).setVisible(true);
            dispose();
        });
        rightPanel.add(btnLogout);

        topBar.add(lblWelcome, BorderLayout.WEST);
        topBar.add(rightPanel, BorderLayout.EAST);

        getContentPane().add(topBar, BorderLayout.NORTH);
        revalidate();
    }

    private void setupTabs() {
        departmentPanel = new DepartmentPanel(handler);
        employeePanel = new EmployeePanel(handler);

        jTabbedPane1.removeAll();
        jTabbedPane1.addTab("Departments", departmentPanel);
        jTabbedPane1.addTab("Employees", employeePanel);
        jTabbedPane1.addChangeListener(e -> {
            if (jTabbedPane1.getSelectedComponent() == departmentPanel) {
                departmentPanel.refreshDepartmentTable();
            } else if (jTabbedPane1.getSelectedComponent() == employeePanel) {
                employeePanel.refreshEmployeeTable();
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Employee Management System");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 756, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 610, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new MainFrame(new EmployeeHandler()).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTabbedPane jTabbedPane1;
    // End of variables declaration//GEN-END:variables
}
