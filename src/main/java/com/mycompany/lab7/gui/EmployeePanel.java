/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.lab7.gui;

import com.mycompany.lab7.handler.EmployeeHandler;
import com.mycompany.lab7.model.Employee;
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
        setHandler(handler);
    }

    public void setHandler(EmployeeHandler handler) {
        this.handler = handler;
        if (this.handler != null) {
            refreshEmployeeTable(this.handler.getAllEmployees());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scrollEmployees = new javax.swing.JScrollPane();
        tblEmployees = new javax.swing.JTable();
        btnAdd = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        lblSearch = new javax.swing.JLabel();

        tblEmployees.setModel(new DefaultTableModel(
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
        scrollEmployees.setViewportView(tblEmployees);

        btnAdd.setText("Add");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnEdit.setText("Edit");
        btnEdit.addActionListener(this::btnEditActionPerformed);

        btnDelete.setText("Delete");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        txtSearch.addActionListener(this::txtSearchActionPerformed);

        btnSearch.setText("Search");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        lblSearch.setText("Employee Search");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollEmployees, javax.swing.GroupLayout.DEFAULT_SIZE, 744, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSearch)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(59, 59, 59)
                        .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(59, 59, 59)
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSearch)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scrollEmployees, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addComponent(lblSearch)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 87, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(84, 84, 84))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {
        if (handler == null) {
            return;
        }

        Frame parent = (Frame) SwingUtilities.getWindowAncestor(this);
        EmployeeDialog dialog = new EmployeeDialog(parent, true, handler);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        refreshEmployeeTable(handler.getAllEmployees());
    }

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {
        if (handler == null) {
            return;
        }

        int selectedRow = tblEmployees.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an employee",
                    "Edit Employee",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int id = Integer.parseInt(tblEmployees.getValueAt(selectedRow, 0).toString());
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

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        if (handler == null) {
            return;
        }

        int selectedRow = tblEmployees.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an employee",
                    "Delete Employee",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int id = Integer.parseInt(tblEmployees.getValueAt(selectedRow, 0).toString());
        String name = tblEmployees.getValueAt(selectedRow, 1).toString();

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

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {
        btnSearchActionPerformed(evt);
    }

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        if (handler == null) {
            return;
        }

        String query = txtSearch.getText().trim();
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
        DefaultTableModel model = (DefaultTableModel) tblEmployees.getModel();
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnSearch;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JScrollPane scrollEmployees;
    private javax.swing.JTable tblEmployees;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
