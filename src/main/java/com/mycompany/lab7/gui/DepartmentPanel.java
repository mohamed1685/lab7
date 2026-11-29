/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.lab7.gui;

import com.mycompany.lab7.handler.EmployeeHandler;
import com.mycompany.lab7.model.Department;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LOQ
 */
public class DepartmentPanel extends javax.swing.JPanel {

    private EmployeeHandler handler;

    public DepartmentPanel() {
        initComponents();
    }

    public DepartmentPanel(EmployeeHandler handler) {
        this();
        setHandler(handler);
    }

    public void setHandler(EmployeeHandler handler) {
        this.handler = handler;
        refreshDepartmentTable();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scrollDepartments = new javax.swing.JScrollPane();
        tblDepartments = new javax.swing.JTable();
        btnAdd = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();

        tblDepartments.setModel(new DefaultTableModel(
            new Object [][] {},
            new String [] {
                "ID", "Department Name", "Employees"
            }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        scrollDepartments.setViewportView(tblDepartments);

        btnAdd.setText("Add");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnEdit.setText("Edit");
        btnEdit.addActionListener(this::btnEditActionPerformed);

        btnDelete.setText("Delete");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollDepartments, javax.swing.GroupLayout.DEFAULT_SIZE, 744, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59)
                .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59)
                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scrollDepartments, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 116, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(84, 84, 84))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {
        if (handler == null) {
            return;
        }

        JTextField txtId = new JTextField();
        JTextField txtName = new JTextField();

        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        inputPanel.add(new JLabel("Department ID:"));
        inputPanel.add(txtId);
        inputPanel.add(new JLabel("Department Name:"));
        inputPanel.add(txtName);

        int result = JOptionPane.showConfirmDialog(
                this,
                inputPanel,
                "Add Department",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String name = txtName.getText().trim();

            handler.addDepartment(new Department(id, name));
            refreshDepartmentTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Department ID must be a valid number.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
            );
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Add Department",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {
        if (handler == null) {
            return;
        }

        int selectedRow = tblDepartments.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a department",
                    "Edit Department",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int id = Integer.parseInt(tblDepartments.getValueAt(selectedRow, 0).toString());
        String currentName = tblDepartments.getValueAt(selectedRow, 1).toString();

        String newName = (String) JOptionPane.showInputDialog(
                this,
                "Department Name:",
                "Edit Department",
                JOptionPane.PLAIN_MESSAGE,
                null,
                null,
                currentName
        );

        if (newName == null) {
            return;
        }

        try {
            handler.updateDepartmentName(id, newName);
            refreshDepartmentTable();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Edit Department",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        if (handler == null) {
            return;
        }

        int selectedRow = tblDepartments.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a department",
                    "Delete Department",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int id = Integer.parseInt(tblDepartments.getValueAt(selectedRow, 0).toString());
        String name = tblDepartments.getValueAt(selectedRow, 1).toString();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete department \"" + name + "\"?",
                "Delete Department",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            handler.removeDepartment(id);
            refreshDepartmentTable();
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Delete Department",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void refreshDepartmentTable() {
        if (handler == null) {
            return;
        }

        DefaultTableModel model = (DefaultTableModel) tblDepartments.getModel();
        model.setRowCount(0);

        List<Department> departments = handler.getAllDepartments();
        for (Department d : departments) {
            int empCount = handler.getEmployeesByDepartment(d.getId()).size();
            model.addRow(new Object[]{
                d.getId(),
                d.getName(),
                empCount
            });
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEdit;
    private javax.swing.JScrollPane scrollDepartments;
    private javax.swing.JTable tblDepartments;
    // End of variables declaration//GEN-END:variables
}
