import com.entities.Alien;
import com.entities.Laptop;
import com.entities.Phones;
import com.entities.Students;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Collection;

public class FetchLazyEagerApp {

    public static void main(String[] args) {



        Configuration configuration = new Configuration().configure().addAnnotatedClass(Students.class).addAnnotatedClass(Laptop.class);
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Alien a1 = session.find(Alien.class, 4);
        System.out.println(a1.getAname());
        Collection<Phones> phones = a1.getPhones();
        for(Phones p : phones )
        {
            System.out.println(p.getBrand());
        }
        transaction.commit();
        session.close();
        sessionFactory.close();
    }
}
