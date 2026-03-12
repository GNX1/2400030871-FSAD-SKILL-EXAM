
package com.klufsd.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Library.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try {
            Transaction tx = session.beginTransaction();

            Library lib = new Library("Java Book", "Hibernate Example", new Date(), "Available");
            session.save(lib);

            tx.commit();
            System.out.println("Record Inserted with ID: " + lib.getId());

            session.beginTransaction();
            Library deleteLib = session.get(Library.class, lib.getId());
            if(deleteLib != null){
                session.delete(deleteLib);
                System.out.println("Record Deleted");
            }
            session.getTransaction().commit();

        } finally {
            session.close();
            factory.close();
        }
    }
}
