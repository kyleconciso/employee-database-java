package controller;

import model.AppModel;
import model.Employee;
import view.AppView;
import view.InsertView;

import java.io.File;

public class AppController {
    private AppModel appModel = null;
    private AppView appView = null;
    private InsertView insertView = null;
    private Employee currentEmployee = null;

    public InsertView getInsertView() {
        return insertView;
    }

    public void setInsertView(InsertView insertView) {
        this.insertView = insertView;
    }

    public AppModel getAppModel() {
        return appModel;
    }

    public void setAppModel(AppModel appModel) {
        this.appModel = appModel;
    }

    public AppView getAppView() {
        return appView;
    }

    public void setAppView(AppView appView) {
        this.appView = appView;
    }

    public void init() {
        appView.setVisible(true);
        insertView.setVisible(false);
    }

    public void update() {
        appModel.update();
    }

    public void edit(Employee e) {
        currentEmployee = e;
        appView.setVisible(false);
        insertView.setFields(e.getName(), e.getEmail(), e.getPassword());
        insertView.setVisible(true);
    }

    public void remove(Employee e) {
        appModel.remove(e);
    }

    public void add() {
        currentEmployee = null;
        appView.setVisible(false);
        insertView.setFields("","","");
        insertView.setVisible(true);
    }

    public void insertFinish() {
        appView.setVisible(true);
        insertView.setVisible(false);
    }

    public void persistEmployee(Employee e) {
        appModel.persist(e);
    }

    public void mergeEmployee(Employee e) {
        appModel.merge(e);
    }

    public Employee getCurrentEmployee() {
        return currentEmployee;
    }

    public void setCurrentEmployee(Employee currentEmployee) {
        this.currentEmployee = currentEmployee;
    }
}
