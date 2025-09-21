package model;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;

public class EmployeeRepository {
    private EntityManagerFactory emf = null;
    private EntityManager em = null;

    public EmployeeRepository () {
        emf = Persistence.createEntityManagerFactory("employees-db");
        em = emf.createEntityManager(); // Name from persistence.xml
    }

    public void persistEmployee(Employee e) {
        em.getTransaction().begin(); // Start transaction
        em.persist(e);
        em.getTransaction().commit(); // Commit changes
    }

    public void mergeEmployee(Employee e) {
        em.getTransaction().begin(); // Start transaction
        em.merge(e);
        em.getTransaction().commit(); // Commit changes
    }

    public void removeEmployee(Employee e) {
        em.getTransaction().begin(); // Start transaction
        em.remove(e);
        em.getTransaction().commit(); // Commit changes
    }

    public Employee find(int id) {
        return em.find(Employee.class, id);
    }

    public List<Employee> list() {
        return em.createQuery("FROM model.Employee m", Employee.class).getResultList();
    }

    public void close() {
        emf.close();
        em.close();
    }
}
