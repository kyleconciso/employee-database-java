package model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;

public class AppModel {
    private ArrayList<Employee> employees = new ArrayList<Employee>();
    private PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private EmployeeRepository employeeRepository = new EmployeeRepository();

    public void addPropertChangeListener(PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(listener);
    }

    public void update() {
        employees.clear();
        employees.addAll(employeeRepository.list());
        pcs.firePropertyChange("update", null, employees);
    }

    public void merge(Employee emp) {
        System.out.println("MERGING");
        employeeRepository.mergeEmployee(emp);
        update();
    }

    public void persist(Employee emp) {
        employeeRepository.persistEmployee(emp);
        update();
    }

    public void remove(Employee emp) {
        employeeRepository.removeEmployee(emp);
        update();
    }



}