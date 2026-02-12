import com.entities.Courses;
import com.entities.FullName;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.internal.SessionFactoryServiceRegistryBuilderImpl;

import javax.imageio.spi.ServiceRegistry;

public class App {

    public static void main(String[] args) {



        Courses courses = null;

        Configuration configuration = new Configuration().configure().addAnnotatedClass(Courses.class);
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        //session.persist(courses);
        //courses = session.find(Courses.class,101);
        courses = session.find(Courses.class, 103);
        System.out.println(courses);
        courses = session.find(Courses.class, 103);
        System.out.println(courses);

        transaction.commit();
        session.close();
        sessionFactory.close();
    }
}
