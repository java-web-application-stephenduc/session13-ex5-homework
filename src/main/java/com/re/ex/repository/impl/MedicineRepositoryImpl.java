package com.re.ex.repository.impl;


import com.re.ex.model.entity.Medicine;
import com.re.ex.repository.MedicineRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional(readOnly = true)
public class MedicineRepositoryImpl implements MedicineRepository {

    private final SessionFactory sessionFactory;

    public MedicineRepositoryImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public List<Medicine> findByName(String name) {
        String hql = "FROM Medicine m WHERE m.name = :name";
        return currentSession().createQuery(hql, Medicine.class)
                .setParameter("name", name)
                .getResultList();
    }

    @Override
    public List<Medicine> findAll() {
        String hql = "FROM Medicine";
        return currentSession().createQuery(hql, Medicine.class).getResultList();
    }

    @Override
    public Medicine findById(Long id) {
        return currentSession().get(Medicine.class, id);
    }
}


