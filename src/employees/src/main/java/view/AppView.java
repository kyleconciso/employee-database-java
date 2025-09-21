package view;

import controller.AppController;
import model.AppModel;
import model.Employee;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class AppView {
    private JTable table1;
    private JButton refreshButton;
    private JButton removeButton;
    private JButton editButton1;
    private JButton addButton;
    private JPanel panelMain;
    private JPanel panelButtons;
    private JFrame frame = new JFrame("Employee Database");


    public AppView() {
        frame.setContentPane(panelMain);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);

        // Setup table model
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Email");
        model.addColumn("Password");
        model.addColumn("Employee");
        table1.setModel(model);

        // Hide employee column
        table1.removeColumn(table1.getColumnModel().getColumn(4));
    }

    public void setVisible(boolean v) {
        frame.setVisible(v);
    }

    private AppController appController = null;
    private AppModel appModel = null;
    private Employee selectedEmployee = null;

    public AppController getAppController() {
        return appController;
    }

    public void setAppController(AppController appController) {
        System.out.println("letsgos");
        System.out.println(addButton);
        this.appController = appController;
        refreshButton.addActionListener(e -> appController.update());
        addButton.addActionListener(e -> {
            System.out.println("letsgo");
            appController.add();
        });
        editButton1.addActionListener(e -> {
            appController.edit(selectedEmployee);
        });
        removeButton.addActionListener(e -> appController.remove(selectedEmployee));
    }

    public AppModel getAppModel() {
        return appModel;
    }

    public Employee getSelectedEmployee() {
        return selectedEmployee;
    }

    public void setSelectedEmployee(Employee selectedEmployee) {
        this.selectedEmployee = selectedEmployee;
    }

    public void setAppModel(AppModel appModel) {
        this.appModel = appModel;

        appModel.addPropertChangeListener(evt -> {
            if (evt.getPropertyName().equals("update")) {
                DefaultTableModel model = (DefaultTableModel) table1.getModel();
                model.setRowCount(0);
                for (Employee e : (ArrayList<Employee>) evt.getNewValue()) {
                    model.addRow(new Object[]{e.getId(), e.getName(), e.getEmail(), e.getPassword(), e});
                }
            }
        });

        table1.getSelectionModel().addListSelectionListener(e -> {
            if (e.getSource()==null) {return;}
            try {
                selectedEmployee = (Employee) table1.getModel().getValueAt(e.getFirstIndex(),4);
                System.out.println(selectedEmployee.getId());
            } catch (Exception ignored) {}
        });



        appModel.update();
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
    }
}
