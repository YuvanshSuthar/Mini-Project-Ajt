package com.portal.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.portal.model.Student;

public class HibernateConfig {
    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            Configuration config = new Configuration();
            config.configure("hibernate.cfg.xml");
            config.addAnnotatedClass(Student.class);
            sessionFactory = config.buildSessionFactory();
        }
        return sessionFactory;
    }
}
