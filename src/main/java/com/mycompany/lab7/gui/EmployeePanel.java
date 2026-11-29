/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.lab7.gui;

import com.mycompany.lab7.handler.EmployeeHandler;
import com.mycompany.lab7.model.Employee;
import com.mycompany.lab7.model.FullTimeEmployee;
import com.mycompany.lab7.model.PartTimeEmployee;
import java.awt.Frame;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LOQ
 */
public class EmployeePanel extends javax.swing.JPanel {

    private EmployeeHandler handler;

    public EmployeePanel() {
        initComponents();
    }

    public EmployeePanel(EmployeeHandler handler) {
        this();
        this.handler = handler;
        refreshEmployeeTable(this.handler.getAllEmployees());
    }

    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        jTable1.setModel(new DefaultTableModel(
            new Object [][] {},
            new String [] {
                "ID", "Name", "Age", "Position", "Department", "Type", "Salary/Pay"
            }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jButton1.setText("Add");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setText("Edit");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("Delete");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jTextField1.addActionListener(this::jTextField1ActionPerformed);

        jButton5.setText("Search");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        jLabel1.setText("Employee Search");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 744, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(59, 59, 59)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(59, 59, 59)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton5)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 87, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(84, 84, 84))
        );
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        if (handler == null) {
            return;
        }

        Frame parent = (Frame) SwingUtilities.getWindowAncestor(this);
        EmployeeDialog dialog = new EmployeeDialog(parent, true, handler);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        refreshEmployeeTable(handler.getAllEmployees());
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        if (handler == null) {
            return;
        }

        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an employee",
                    "Edit Employee",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int id = Integer.parseInt(jTable1.getValueAt(selectedRow, 0).toString());
        Employee employee = handler.findEmployeeById(id);
        if (employee == null) {
            return;
        }

        Frame parent = (Frame) SwingUtilities.getWindowAncestor(this);
        EmployeeDialog dialog = new EmployeeDialog(parent, true, handler, employee);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        refreshEmployeeTable(handler.getAllEmployees());
    }

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        if (handler == null) {
            return;
        }

        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an employee",
                    "Delete Employee",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int id = Integer.parseInt(jTable1.getValueAt(selectedRow, 0).toString());
        String name = jTable1.getValueAt(selectedRow, 1).toString();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete employee \"" + name + "\"?",
                "Delete Employee",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        handler.removeEmployee(id);
        refreshEmployeeTable(handler.getAllEmployees());
    }

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {
        jButton5ActionPerformed(evt);
    }

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {
        if (handler == null) {
            return;
        }

        String query = jTextField1.getText().trim();
        if (query.isEmpty()) {
            refreshEmployeeTable(handler.getAllEmployees());
            return;
        }

        Integer targetId = null;
        try {
            targetId = Integer.parseInt(query);
        } catch (NumberFormatException ignored) {
        }

        String lowerQuery = query.toLowerCase();
        List<Employee> matches = new java.util.ArrayList<>();

        for (Employee e : handler.getAllEmployees()) {
            boolean idMatch = (targetId != null && e.getId() == targetId);
            boolean nameMatch = (e.getFullName() != null
                    && e.getFullName().toLowerCase().contains(lowerQuery));
            boolean deptMatch = (e.getDepartment() != null
                    && e.getDepartment().getName() != null
                    && e.getDepartment().getName().toLowerCase().contains(lowerQuery));

            if (idMatch || nameMatch || deptMatch) {
                matches.add(e);
            }
        }

        if (matches.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "No matching employees found.",
                    "Search Employee",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }

        refreshEmployeeTable(matches);
    }

    public void refreshEmployeeTable() {
        if (handler != null) {
            refreshEmployeeTable(handler.getAllEmployees());
        }
    }

    public void refreshEmployeeTable(List<Employee> list) {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        for (Employee e : list) {
            String deptName = (e.getDepartment() != null) ? e.getDepartment().getName() : "";
            model.addRow(new Object[]{
                e.getId(),
                e.getFullName(),
                e.getAge(),
                e.getPosition(),
                deptName,
                e.getEmployeeType(),
                e.calculateMonthlySalary()
            });
        }
    }

    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
}
