import com.entities.Alien;
import com.entities.Laptop;
import com.entities.Phones;
import com.entities.Students;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class LazyEagerApp {

    public static void main(String[] args) {

        Alien alien = new Alien();
        alien.setAid(3);
        alien.setAname("Ashok");

        Alien alien1 = new Alien();
        alien1.setAid(4);
        alien1.setAname("Jagadeesh");

        Phones phone1 = new Phones();
        phone1.setPid(107);
        phone1.setBrand("Moto");
        phone1.setPrice(40000);

        Phones phone2 = new Phones();
        phone2.setPid(108);
        phone2.setBrand("realme");
        phone2.setPrice(35000);

        Phones phone3 = new Phones();
        phone3.setPid(109);
        phone3.setBrand("redmi");
        phone3.setPrice(25000);

        phone1.setAlien(alien1);
        phone2.setAlien(alien1);
        phone3.setAlien(alien);

        alien1.getPhones().add(phone1);
        alien1.getPhones().add(phone2);
        alien.getPhones().add(phone3);


        Configuration configuration = new Configuration().configure().addAnnotatedClass(Students.class).addAnnotatedClass(Laptop.class);
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(alien);
        session.persist(alien1);
        transaction.commit();
        session.close();
        sessionFactory.close();
    }
}
