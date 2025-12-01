package services;

import dbconnector.DatabaseConnector;
import entity.Student;
import jakarta.persistence.*;

public class StudentService {

    private static EntityManagerFactory emf;

    static {
        try {
            // Create DB first
            DatabaseConnector.createDatabase();

            // Load persistence.xml
            emf = Persistence.createEntityManagerFactory("kitti");

            System.out.println("Connected to studentservletcrud database!");
        }
        catch (Exception e) {
            System.out.println("EMF creation failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Add student
    public static void addStudent(Student student) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        em.persist(student);
        tx.commit();
        em.close();
    }

    //2.Display student details
    public static Student displayStudent(int id){
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();

        Student student1 = em.find(Student.class,id);
        em.close();
        tx.commit();
        return student1;
    }

//3. Update Student details
public static boolean updateStudent(int id, String name, String department) {

    EntityManager em = emf.createEntityManager();
    EntityTransaction tx = em.getTransaction();

    // Fetch student using id
    Student st = em.find(Student.class, id);

    if (st == null) {
        em.close();
        return false;
    }

    tx.begin();

    st.setName(name);
    st.setDept(department);

    tx.commit();
    em.close();
    return true;
}

    //4. Display all students details
    public static java.util.List<Student> getAllStudents() {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        java.util.List<Student> list = em.createQuery("SELECT s FROM Student s", Student.class).getResultList();
        tx.commit();
        em.close();

        return list;
    }

    //5. Delete Student details

    public static boolean deleteStudent(int id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        Student s = em.find(Student.class, id);

        if (s == null) {
            em.close();
            return false;
        }

        tx.begin();
        em.remove(s);
        tx.commit();
        em.close();

        return true;
    }

}
