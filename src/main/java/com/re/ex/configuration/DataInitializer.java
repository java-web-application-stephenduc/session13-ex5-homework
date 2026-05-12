package com.re.ex.configuration;

import com.re.ex.model.entity.Medicine;
import org.hibernate.SessionFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer implements CommandLineRunner {

    private final SessionFactory sessionFactory;

    public DataInitializer(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        var session = sessionFactory.getCurrentSession();
        // insert some sample medicines if not present
        Long count = session.createQuery("select count(m) from Medicine m", Long.class).uniqueResult();
        if (count == 0) {
            session.persist(new Medicine("Paracetamol", "tablet"));
            session.persist(new Medicine("Amoxicillin", "capsule"));
            session.persist(new Medicine("Ibuprofen", "tablet"));
        }
    }
}

