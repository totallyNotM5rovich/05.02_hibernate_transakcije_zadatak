//Kreirati novi Java projekt koji će sadržavati perzistentnu klasu „Product” s varijablama „id” (Long), „name” (String) i „price” (BigDecimal) te odgovarajuću konfiguraciju u datoteci „hibernate.cfg.xml”.
//Kreirati novu klasu s „main” metodom koja će učitavati konfiguraciju te pozivati metode „addProduct”, „updateProduct” i „deleteProduct”, ali uz korištenje Hibernate sesije i transakcija.
//Svaka metoda mora na početku pokrenuti transakciju, obaviti operaciju s bazom podataka (spremanje, ažuriranje ili brisanje), obaviti „commit” ili „rollback” (u slučaju pogreške) te zatvoriti Hibernate sesiju.
//
//Primjer implementacije metode "addProduct" može izgledati ovako:
//
//public static void addProduct(Product product) {
//    Session session = sessionFactory.openSession();
//    Transaction transaction = null;
//    try {
//        transaction = session.beginTransaction();
//        session.save(product);
//        transaction.commit();
//        System.out.println("Product added successfully!");
//    }
//    catch (Exception e) {
//        if (transaction != null)
//        {
//        transaction.rollback();
//        }
//        e.printStackTrace();
//     }
//    finally {
//        session.close();}}

package org.example;

import org.example.model.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.math.BigDecimal;

public class Main {
    private static SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

    public static void main(String[] args) {
        Product product = new Product("Product", new BigDecimal("1234.99"));

        addProduct(product);

        updateProduct(product, new BigDecimal("1324.99"));

        deleteProduct(product);

        sessionFactory.close();
    }

    private static void addProduct(Product product) {
        Session s = sessionFactory.openSession();
        Transaction t = null;

        try {
            t = s.beginTransaction();
            s.persist(product);
            t.commit();
            System.out.println("Uspjesno dodavanje proizvoda.");
        } catch (Exception e) {
            if (t != null) {
                t.rollback();
                System.out.println("Neuspjesno dodavanje proizvoda.");
            }
            e.printStackTrace();
        }
        s.close();
    }

    private static void updateProduct(Product product, BigDecimal novaCijena) {
        Session s = sessionFactory.openSession();
        Transaction t = null;

        try {
            t = s.beginTransaction();
            Product azuriraniProizvod = s.get(Product.class, product.getId());
            azuriraniProizvod.setPrice(novaCijena);
            s.merge(azuriraniProizvod);
            t.commit();
            System.out.println("Uspjesno azuriranje proizvoda.");
        } catch (Exception e) {
            if (t != null) {
                t.rollback();
                System.out.println("Neuspjesno azuriranje proizvoda.");
            }
            e.printStackTrace();
        }
        s.close();
    }

    private static void deleteProduct(Product product) {
        Session s = sessionFactory.openSession();
        Transaction t = null;

        try {
            t = s.beginTransaction();
            Product brisanje = s.get(Product.class, product.getId());
            s.remove(brisanje);
            t.commit();
            System.out.println("Uspjesno brisanje proizvoda.");
        } catch (Exception e) {
            if (t != null) {
                t.rollback();
                System.out.println("Neuspjesno brisanje proizvoda.");
            }
            e.printStackTrace();
        }
        s.close();
    }



}