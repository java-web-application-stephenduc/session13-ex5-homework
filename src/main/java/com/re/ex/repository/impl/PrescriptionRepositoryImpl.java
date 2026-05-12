package com.re.ex.repository.impl;

import com.re.ex.model.entity.Prescription;
import com.re.ex.model.entity.PrescriptionDetail;
import com.re.ex.repository.PrescriptionRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class PrescriptionRepositoryImpl implements PrescriptionRepository {

    private final SessionFactory sessionFactory;

    public PrescriptionRepositoryImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Prescription> findAll() {
        String hql = "FROM Prescription p ORDER BY p.id DESC";
        return currentSession().createQuery(hql, Prescription.class).getResultList();
    }

    @Override
    @Transactional(readOnly = true)
    public Prescription findById(Long id) {
        return currentSession().get(Prescription.class, id);
    }

    @Override
    public void save(Prescription prescription) {
        // ensure bi-directional relationships are set
        if (prescription.getDetails() != null) {
            for (PrescriptionDetail d : prescription.getDetails()) {
                d.setPrescription(prescription);
            }
        }
        if (prescription.getId() == null) {
            currentSession().persist(prescription);
        } else {
            currentSession().merge(prescription);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Prescription> findByPatientCode(String patientCode) {
        String hql = "FROM Prescription p WHERE p.patientCode = :code";
        return currentSession().createQuery(hql, Prescription.class)
                .setParameter("code", patientCode)
                .getResultList();
    }
}


