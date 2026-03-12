package com.klef.fsad.exam;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * HibernateUtil
 * ─────────────
 * Utility class that creates and holds a single shared SessionFactory.
 * The SessionFactory is expensive to build, so it is created once
 * (singleton) and reused throughout the application lifecycle.
 *
 * Package : com.klef.fsad.exam
 */
public class HibernateUtil {

    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            // Load configuration from src/main/resources/hibernate.cfg.xml
            Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
            return configuration.buildSessionFactory();
        } catch (Exception ex) {
            System.err.println("SessionFactory creation failed: " + ex.getMessage());
            throw new ExceptionInInitializerError(ex);
        }
    }

    /** Returns the singleton SessionFactory */
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    /** Call at application shutdown to release all JDBC connections */
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            System.out.println("SessionFactory closed.");
        }
    }
}
