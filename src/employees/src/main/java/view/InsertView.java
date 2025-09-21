package view;

import controller.AppController;
import model.Employee;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InsertView {
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;
    private JButton saveButton;
    private JButton cancelButton;
    private JPanel JPanel2;
    private JPanel JPanel1;
    private JFrame frame;


    public InsertView() {
        frame = new JFrame("Add/Edit Employee");
        frame.setContentPane(JPanel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
    }

    public void setVisible(boolean v) {
        frame.setVisible(v);
    }

    public void setFields(String name, String email, String passwords) {
        textField1.setText(name);
        textField2.setText(email);
        textField3.setText(passwords);
    }

    AppController appController;
    public AppController getAppController() {
        return appController;
    }

    public void setAppController(AppController appController) {
        this.appController = appController;

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {appController.insertFinish();}
        });

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Employee emp = appController.getCurrentEmployee();
                if (emp==null) {
                    emp = new Employee();
                    emp.setName(textField1.getText());
                    emp.setEmail(textField2.getText());
                    emp.setPassword(textField3.getText());
                    appController.persistEmployee(emp);
                } else {
                    emp.setName(textField1.getText());
                    emp.setEmail(textField2.getText());
                    emp.setPassword(textField3.getText());
                    appController.mergeEmployee(emp);
                }
                appController.insertFinish();
            }
        });
    }

}
