package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");

        try (SessionFactory sessionFactory = configuration.buildSessionFactory()) {
            insertMovieRecords(sessionFactory);
            displayMovies(sessionFactory, "Records After Insert Operation");

            updateMovieUsingHQL(sessionFactory, 102, "RRR - Updated", "BLOCKBUSTER");
            displayMovies(sessionFactory, "Records After HQL Update Operation");
        }
    }

    // I. Insert records using persistent objects
    private static void insertMovieRecords(SessionFactory sessionFactory) {
        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();

            Movie m1 = new Movie(101, "Baahubali", "2015-07-10", "RELEASED", "Action", "Telugu", 8.1);
            Movie m2 = new Movie(102, "RRR", "2022-03-25", "RELEASED", "Action Drama", "Telugu", 8.0);
            Movie m3 = new Movie(103, "Kalki 2898 AD", "2024-06-27", "RELEASED", "Sci-Fi", "Telugu", 7.5);
            Movie m4 = new Movie(104, "Pushpa 2", "2024-12-05", "RELEASED", "Action", "Telugu", 7.8);

            // merge avoids duplicate primary key error if the program is run more than once
            session.merge(m1);
            session.merge(m2);
            session.merge(m3);
            session.merge(m4);

            transaction.commit();
            System.out.println("\nMovie records inserted successfully using persistent objects.");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    // II. Update Name and Status based on ID using HQL with positional parameters
    private static void updateMovieUsingHQL(SessionFactory sessionFactory, int movieId, String newName, String newStatus) {
        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();

            String hql = "update Movie set name = ?1, status = ?2 where id = ?3";
            MutationQuery query = session.createMutationQuery(hql);
            query.setParameter(1, newName);
            query.setParameter(2, newStatus);
            query.setParameter(3, movieId);

            int rowsUpdated = query.executeUpdate();
            transaction.commit();

            System.out.println("\nHQL update completed. Rows updated: " + rowsUpdated);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    private static void displayMovies(SessionFactory sessionFactory, String title) {
        try (Session session = sessionFactory.openSession()) {
            Query<Movie> query = session.createQuery("from Movie order by id", Movie.class);
            List<Movie> movies = query.list();

            System.out.println("\n========== " + title + " ==========");
            for (Movie movie : movies) {
                System.out.println(movie);
            }
        }
    }
}
