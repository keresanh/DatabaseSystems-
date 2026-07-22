package dao;

import entities.Osoby;
import jakarta.persistence.EntityManager;

public class OsobyDAO extends BaseDAO<Osoby> {

    public OsobyDAO(EntityManager em) {
        super(Osoby.class, em);
    }

    public Osoby findByJmeno(String jmeno) {
        return entityManager.createQuery(
                        "SELECT o FROM Osoby o WHERE o.jmeno = :jmeno", Osoby.class)
                .setParameter("jmeno", jmeno)
                .setMaxResults(1)
                .getSingleResult();
    }
}