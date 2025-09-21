import javax.persistence.*;
import javax.swing.*;

import controller.AppController;
import model.*;
import view.AppView;
import view.InsertView;

import java.io.File;

public class App {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Models
                AppModel appModel = null;

                // First time database initialization (adding sample employees)
                File f = new File(System.getProperty("user.home")+"/Data/employees.mv.db");
                System.out.println(f.getAbsolutePath());
                if(!f.exists() || f.isDirectory()) {
                    appModel = new AppModel();
                    Employee emp1 = new Employee();
                    emp1.setName("Jasmine Reyes");
                    emp1.setEmail("jasmine.reyes@company.com");
                    emp1.setPassword("jfR4$8zK");
                    appModel.persist(emp1);

                    Employee emp2 = new Employee();
                    emp2.setName("Carlos Bautista");
                    emp2.setEmail("carlos.bautista@company.com");
                    emp2.setPassword("ChocolateCake!");
                    appModel.persist(emp2);

                    Employee emp3 = new Employee();
                    emp3.setName("Angela Santos");
                    emp3.setEmail("angela.santos@company.com");
                    emp3.setPassword("ang3la_s@nt0s");
                    appModel.persist(emp3);

                    Employee emp4 = new Employee();
                    emp4.setName("Miguel Navarro");
                    emp4.setEmail("miguel.navarro@company.com");
                    emp4.setPassword("travel123");
                    appModel.persist(emp4);

                    Employee emp5 = new Employee();
                    emp5.setName("Sofia Tan");
                    emp5.setEmail("sofia.tan@company.com");
                    emp5.setPassword("BakingQueen2024");
                    appModel.persist(emp5);

                    Employee emp6 = new Employee();
                    emp6.setName("Rafael Cruz");
                    emp6.setEmail("rafael.cruz@company.com");
                    emp6.setPassword("sportsFan99");
                    appModel.persist(emp6);

                    Employee emp7 = new Employee();
                    emp7.setName("Lara Mendoza");
                    emp7.setEmail("lara.mendoza@company.com");
                    emp7.setPassword("cats4life");
                    appModel.persist(emp7);

                    Employee emp8 = new Employee();
                    emp8.setName("Diego Salazar");
                    emp8.setEmail("diego.salazar@company.com");
                    emp8.setPassword("gamer2024");
                    appModel.persist(emp8);

                    Employee emp9 = new Employee();
                    emp9.setName("Isabella Cruz");
                    emp9.setEmail("isabella.cruz@company.com");
                    emp9.setPassword("freeSpirit*");
                    appModel.persist(emp9);

                    Employee emp10 = new Employee();
                    emp10.setName("Marco Villanueva");
                    emp10.setEmail("marco.villanueva@company.com");
                    emp10.setPassword("basketball_king");
                    appModel.persist(emp10);

                    Employee emp11 = new Employee();
                    emp11.setName("Veronica De Leon");
                    emp11.setEmail("veronica.deleon@company.com");
                    emp11.setPassword("dramaQueen2024");
                    appModel.persist(emp11);

                    Employee emp12 = new Employee();
                    emp12.setName("Joshua Ramos");
                    emp12.setEmail("joshua.ramos@company.com");
                    emp12.setPassword("rock3tScience");
                    appModel.persist(emp12);

                    Employee emp13 = new Employee();
                    emp13.setName("Camille Garcia");
                    emp13.setEmail("camille.garcia@company.com");
                    emp13.setPassword("fashionGuru");
                    appModel.persist(emp13);

                    Employee emp14 = new Employee();
                    emp14.setName("Luis Torres");
                    emp14.setEmail("luis.torres@company.com");
                    emp14.setPassword("musicLover2024");
                    appModel.persist(emp14);

                    Employee emp15 = new Employee();
                    emp15.setName("Elaine Diaz");
                    emp15.setEmail("elaine.diaz@company.com");
                    emp15.setPassword("techNerd#2024");
                    appModel.persist(emp15);

                    Employee emp16 = new Employee();
                    emp16.setName("Victor Cruz");
                    emp16.setEmail("victor.cruz@company.com");
                    emp16.setPassword("mathWhiz!");
                    appModel.persist(emp16);

                    Employee emp17 = new Employee();
                    emp17.setName("Alyssa Mercado");
                    emp17.setEmail("alyssa.mercado@company.com");
                    emp17.setPassword("yogaMaster");
                    appModel.persist(emp17);

                    Employee emp18 = new Employee();
                    emp18.setName("Enrique Lopez");
                    emp18.setEmail("enrique.lopez@company.com");
                    emp18.setPassword("cheesyJokes2024");
                    appModel.persist(emp18);

                    Employee emp19 = new Employee();
                    emp19.setName("Bianca Flores");
                    emp19.setEmail("bianca.flores@company.com");
                    emp19.setPassword("frontendGenius");
                    appModel.persist(emp19);

                    Employee emp20 = new Employee();
                    emp20.setName("Paolo Reyes");
                    emp20.setEmail("paolo.reyes@company.com");
                    emp20.setPassword("codeMaster123!");
                    appModel.persist(emp20);
                } else {
                    appModel = new AppModel();
                }


                // Views
                AppView appView = new AppView();
                InsertView insertView = new InsertView();
                // Controllers
                AppController appController = new AppController();

                // Link views
                appView.setAppController(appController);
                appView.setAppModel(appModel);
                insertView.setAppController(appController);
                // Link controllers
                appController.setAppModel(appModel);
                appController.setAppView(appView);
                appController.setInsertView(insertView);
                // Init main controller
                appController.init();
            }
        });

    }
}
