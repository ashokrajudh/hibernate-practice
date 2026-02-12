import com.entities.Courses;
import com.entities.FullName;
import com.entities.Laptop;
import com.entities.Students;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MappingsApp {

    public static void main(String[] args) {

        Laptop laptop = new Laptop();
        laptop.setLaptopID(101);
        laptop.setLaptopName("DELL");



        Students student = new Students();
        student.setStudentName("Ashok");
        student.setRollNumber(1);
        student.setMarks(75);
        student.getLaptop().add(laptop);
        laptop.getStudent().add(student);
        Configuration configuration = new Configuration().configure().addAnnotatedClass(Students.class).addAnnotatedClass(Laptop.class);
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(student);
        session.persist(laptop);

        //courses = session.find(Courses.class,101);
        System.out.println(student);
        System.out.println(laptop);

        transaction.commit();
        session.close();
        sessionFactory.close();
    }
}
