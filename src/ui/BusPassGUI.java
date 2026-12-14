package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import model.Student;
import model.BusPass;
import service.PassService;

public class BusPassGUI extends JFrame {

    private JTextField txtStudentId;
    private JTextField txtName;
    private JTextField txtEmail;
    private JTextField txtDepartment;
    private JTextField txtUniversity;
    private JTextField txtPassId;
    private JTextField txtIssueDate;
    private JTextField txtExpiryDate;

    private JButton btnAdd;
    private JButton btnSearch;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;

    private JTable passTable;
    private DefaultTableModel tableModel;

    private PassService passService;

    public BusPassGUI() {

        passService = new PassService();

        setTitle("Student Digital Bus Pass Management System");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
            "STUDENT DIGITAL BUS PASS MANAGEMENT SYSTEM",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 20));

        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(8, 2, 10, 10));

        formPanel.setBorder(
            BorderFactory.createTitledBorder("Student & Pass Information")
        );

        formPanel.add(new JLabel("Student ID:"));
        txtStudentId = new JTextField();
        formPanel.add(txtStudentId);

        formPanel.add(new JLabel("Student Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Department:"));
        txtDepartment = new JTextField();
        formPanel.add(txtDepartment);

        formPanel.add(new JLabel("University:"));
        txtUniversity = new JTextField();
        formPanel.add(txtUniversity);

        formPanel.add(new JLabel("Pass ID:"));
        txtPassId = new JTextField();
        formPanel.add(txtPassId);

        formPanel.add(new JLabel("Issue Date:"));
        txtIssueDate = new JTextField();
        formPanel.add(txtIssueDate);

        formPanel.add(new JLabel("Expiry Date:"));
        txtExpiryDate = new JTextField();
        formPanel.add(txtExpiryDate);

        String[] columns = {
            "Student ID",
            "Name",
            "Email",
            "Department",
            "University",
            "Pass ID",
            "Issue Date",
            "Expiry Date"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        passTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(passTable);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Student Bus Pass Records")
        );

        JPanel centerPanel = new JPanel(
            new GridLayout(1, 2, 15, 15)
        );

        centerPanel.add(formPanel);
        centerPanel.add(scrollPane);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 5, 10, 10)
        );

        btnAdd = new JButton("Add Pass");
        btnSearch = new JButton("Search");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        btnAdd.addActionListener(e -> addPass());

        btnSearch.addActionListener(e -> searchPass());

        btnUpdate.addActionListener(e -> updatePass());

        btnDelete.addActionListener(e -> deletePass());

        btnClear.addActionListener(e -> clearFields());

        passTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                loadSelectedPass();
            }
        });

        setVisible(true);
    }

    private void addPass() {

        if (!validateFields()) {
            return;
        }

        Student student = new Student(
            txtStudentId.getText().trim(),
            txtName.getText().trim(),
            txtEmail.getText().trim(),
            txtDepartment.getText().trim(),
            txtUniversity.getText().trim()
        );

        BusPass pass = new BusPass(
            txtPassId.getText().trim(),
            txtIssueDate.getText().trim(),
            txtExpiryDate.getText().trim()
        );

        boolean added = passService.addPass(student, pass);

        if (added) {

            refreshTable();

            JOptionPane.showMessageDialog(
                this, "Student Bus Pass Added Successfully!"
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                this, "Pass ID Already Exists!"
            );
        }
    }

    private void searchPass() {

        String id = txtPassId.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please Enter Pass ID."
            );

            return;
        }

        BusPass pass = passService.searchPass(id);
        Student student = passService.searchStudent(id);

        if (pass != null && student != null) {

            txtStudentId.setText(student.getStudentId());
            txtName.setText(student.getName());
            txtEmail.setText(student.getEmail());
            txtDepartment.setText(student.getDepartment());
            txtUniversity.setText(student.getUniversity());

            txtIssueDate.setText(pass.getIssueDate());
            txtExpiryDate.setText(pass.getExpiryDate());

            JOptionPane.showMessageDialog(
                this, "Pass Found Successfully!"
            );

        } else {

            JOptionPane.showMessageDialog(
                this, "Pass Not Found!"
            );
        }
    }

    private void updatePass() {

        if (!validateFields()) {
            return;
        }

        String id = txtPassId.getText().trim();

        boolean updated = passService.updatePass(
            id,
            txtName.getText().trim(),
            txtEmail.getText().trim(),
            txtDepartment.getText().trim(),
            txtUniversity.getText().trim(),
            txtExpiryDate.getText().trim()
        );

        if (updated) {

            refreshTable();

            JOptionPane.showMessageDialog(
                this, "Pass Updated Successfully!"
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                this, "Pass Not Found!"
            );
        }
    }

    private void deletePass() {

        String id = txtPassId.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please Enter Pass ID."
            );

            return;
        }

        boolean deleted = passService.deletePass(id);

        if (deleted) {

            refreshTable();

            JOptionPane.showMessageDialog(
                this, "Pass Deleted Successfully!"
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                this, "Pass Not Found!"
            );
        }
    }

    private void clearFields() {

        txtStudentId.setText("");
        txtName.setText("");
        txtEmail.setText("");
        txtDepartment.setText("");
        txtUniversity.setText("");
        txtPassId.setText("");
        txtIssueDate.setText("");
        txtExpiryDate.setText("");

        passTable.clearSelection();
    }

    private boolean validateFields() {

        if (txtStudentId.getText().trim().isEmpty()
            || txtName.getText().trim().isEmpty()
            || txtEmail.getText().trim().isEmpty()
            || txtDepartment.getText().trim().isEmpty()
            || txtUniversity.getText().trim().isEmpty()
            || txtPassId.getText().trim().isEmpty()
            || txtIssueDate.getText().trim().isEmpty()
            || txtExpiryDate.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please Fill In All Fields."
            );

            return false;
        }

        return true;
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (int i = 0; i < passService.getAllStudents().size(); i++) {

            Student s = passService.getAllStudents().get(i);

            BusPass p = passService.getAllPasses().get(i);

            Object[] row = {
                s.getStudentId(),
                s.getName(),
                s.getEmail(),
                s.getDepartment(),
                s.getUniversity(),
                p.getPassId(),
                p.getIssueDate(),
                p.getExpiryDate()
            };

            tableModel.addRow(row);
        }
    }

    private void loadSelectedPass() {

        int selectedRow = passTable.getSelectedRow();

        if (selectedRow >= 0) {

            txtStudentId.setText(
                tableModel.getValueAt(selectedRow, 0).toString()
            );

            txtName.setText(
                tableModel.getValueAt(selectedRow, 1).toString()
            );

            txtEmail.setText(
                tableModel.getValueAt(selectedRow, 2).toString()
            );

            txtDepartment.setText(
                tableModel.getValueAt(selectedRow, 3).toString()
            );

            txtUniversity.setText(
                tableModel.getValueAt(selectedRow, 4).toString()
            );

            txtPassId.setText(
                tableModel.getValueAt(selectedRow, 5).toString()
            );

            txtIssueDate.setText(
                tableModel.getValueAt(selectedRow, 6).toString()
            );

            txtExpiryDate.setText(
                tableModel.getValueAt(selectedRow, 7).toString()
            );
        }
    }
}