/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package com.mycompany.lab7.gui;

import com.mycompany.lab7.handler.EmployeeHandler;
import com.mycompany.lab7.model.Department;
import com.mycompany.lab7.model.Employee;
import com.mycompany.lab7.model.FullTimeEmployee;
import com.mycompany.lab7.model.PartTimeEmployee;
import javax.swing.JOptionPane;

/**
 *
 * @author mohamed-amr
 */
public class EmployeeDialog extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EmployeeDialog.class.getName());
    private EmployeeHandler handler;
    private Employee editingEmployee;

    public EmployeeDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        getRootPane().setDefaultButton(btnSave);
    }

    public EmployeeDialog(java.awt.Frame parent, boolean modal, EmployeeHandler handler) {
        this(parent, modal);
        this.handler = handler;
        setTitle("Add Employee");
        loadDepartments();
        updatePayLabels();
    }

    public EmployeeDialog(java.awt.Frame parent, boolean modal, EmployeeHandler handler, Employee employee) {
        this(parent, modal, handler);
        this.editingEmployee = employee;
        if (employee != null) {
            setTitle("Edit Employee");
            fillEmployeeFields(employee);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblId = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        lblAge = new javax.swing.JLabel();
        lblPosition = new javax.swing.JLabel();
        lblDepartment = new javax.swing.JLabel();
        lblEmployeeType = new javax.swing.JLabel();
        lblPay1 = new javax.swing.JLabel();
        lblPay2 = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        txtName = new javax.swing.JTextField();
        txtAge = new javax.swing.JTextField();
        txtPosition = new javax.swing.JTextField();
        txtPay1 = new javax.swing.JTextField();
        txtPay2 = new javax.swing.JTextField();
        cmbDepartment = new javax.swing.JComboBox<>();
        cmbEmployeeType = new javax.swing.JComboBox<>();
        btnSave = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblId.setText("Employee ID");

        lblName.setText("Full Name");

        lblAge.setText("Age");

        lblPosition.setText("Position");

        lblDepartment.setText("Department");

        lblEmployeeType.setText("Employee Type");

        lblPay1.setText("Basic Salary");

        lblPay2.setText("Monthly Bonus");

        cmbEmployeeType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Full-Time", "Part-Time" }));
        cmbEmployeeType.addActionListener(this::cmbEmployeeTypeActionPerformed);

        btnSave.setText("Save");
        btnSave.addActionListener(this::btnSaveActionPerformed);

        btnCancel.setText("Cancel");
        btnCancel.addActionListener(this::btnCancelActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblId)
                    .addComponent(lblName)
                    .addComponent(lblAge)
                    .addComponent(lblPosition)
                    .addComponent(lblDepartment)
                    .addComponent(lblEmployeeType)
                    .addComponent(lblPay1)
                    .addComponent(lblPay2))
                .addGap(44, 44, 44)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cmbEmployeeType, 0, 140, Short.MAX_VALUE)
                    .addComponent(txtPay1)
                    .addComponent(txtPay2)
                    .addComponent(cmbDepartment, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPosition)
                    .addComponent(txtAge)
                    .addComponent(txtName)
                    .addComponent(txtId))
                .addGap(70, 70, 70)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(48, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblId)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblName)
                            .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblAge)
                            .addComponent(txtAge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPosition)
                    .addComponent(txtPosition, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblDepartment)
                            .addComponent(cmbDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblEmployeeType)
                            .addComponent(cmbEmployeeType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPay1)
                    .addComponent(txtPay1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPay2)
                    .addComponent(txtPay2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(48, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbEmployeeTypeActionPerformed(java.awt.event.ActionEvent evt) {
        updatePayLabels();
    }

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        dispose();
    }//GEN-LAST:event_btnCancelActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        if (handler == null) {
            return;
        }

        String idText = txtId.getText().trim();
        String name = txtName.getText().trim();
        String ageText = txtAge.getText().trim();
        String position = txtPosition.getText().trim();
        String pay1Text = txtPay1.getText().trim();
        String pay2Text = txtPay2.getText().trim();
        Department dept = (Department) cmbDepartment.getSelectedItem();

        if (idText.isEmpty() || name.isEmpty() || ageText.isEmpty()
                || position.isEmpty() || pay1Text.isEmpty() || pay2Text.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all required fields.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (dept == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select or add a department first.",
                    "Missing Department",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            int id = Integer.parseInt(idText);
            int age = Integer.parseInt(ageText);
            double pay1 = Double.parseDouble(pay1Text);
            double pay2 = Double.parseDouble(pay2Text);

            if (age <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Age must be a positive integer.",
                        "Invalid Age",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            if (pay1 < 0 || pay2 < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Salary, bonus, hourly rate, and working hours cannot be negative.",
                        "Invalid Pay Values",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            String type = (String) cmbEmployeeType.getSelectedItem();
            Employee employee;
            if ("Part-Time".equals(type)) {
                employee = new PartTimeEmployee(id, name, age, dept, position, pay1, pay2);
            } else {
                employee = new FullTimeEmployee(id, name, age, dept, position, pay1, pay2);
            }

            if (editingEmployee == null) {
                handler.addEmployee(employee);
                JOptionPane.showMessageDialog(
                        this,
                        "Employee added successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                handler.updateEmployee(editingEmployee.getId(), employee);
                JOptionPane.showMessageDialog(
                        this,
                        "Employee updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers for ID, Age, and Pay fields.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
            );
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Save Employee",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_btnSaveActionPerformed

    private void loadDepartments() {
        cmbDepartment.removeAllItems();
        if (handler == null) {
            return;
        }
        for (Department department : handler.getAllDepartments()) {
            cmbDepartment.addItem(department);
        }
    }

    private void updatePayLabels() {
        String type = (String) cmbEmployeeType.getSelectedItem();
        if ("Part-Time".equals(type)) {
            lblPay1.setText("Hourly Rate");
            lblPay2.setText("Hours Worked");
        } else {
            lblPay1.setText("Basic Salary");
            lblPay2.setText("Monthly Bonus");
        }
    }

    private void fillEmployeeFields(Employee employee) {
        txtId.setText(String.valueOf(employee.getId()));
        txtName.setText(employee.getFullName());
        txtAge.setText(String.valueOf(employee.getAge()));
        txtPosition.setText(employee.getPosition());

        if (employee.getDepartment() != null) {
            cmbDepartment.setSelectedItem(employee.getDepartment());
        }

        if (employee instanceof FullTimeEmployee ft) {
            cmbEmployeeType.setSelectedItem("Full-Time");
            txtPay1.setText(String.valueOf(ft.getBasicSalary()));
            txtPay2.setText(String.valueOf(ft.getMonthlyBonus()));
        } else if (employee instanceof PartTimeEmployee pt) {
            cmbEmployeeType.setSelectedItem("Part-Time");
            txtPay1.setText(String.valueOf(pt.getHourlyRate()));
            txtPay2.setText(String.valueOf(pt.getHoursWorkedPerMonth()));
        }
        updatePayLabels();
    }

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

        java.awt.EventQueue.invokeLater(() -> {
            EmployeeDialog dialog = new EmployeeDialog(new javax.swing.JFrame(), true);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnSave;
    private javax.swing.JComboBox<com.mycompany.lab7.model.Department> cmbDepartment;
    private javax.swing.JComboBox<String> cmbEmployeeType;
    private javax.swing.JLabel lblAge;
    private javax.swing.JLabel lblDepartment;
    private javax.swing.JLabel lblEmployeeType;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblPay1;
    private javax.swing.JLabel lblPay2;
    private javax.swing.JLabel lblPosition;
    private javax.swing.JTextField txtAge;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtPay1;
    private javax.swing.JTextField txtPay2;
    private javax.swing.JTextField txtPosition;
    // End of variables declaration//GEN-END:variables
}
