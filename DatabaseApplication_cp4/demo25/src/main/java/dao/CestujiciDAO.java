package dao;

import entities.Cestujici;
import jakarta.persistence.EntityManager;

public class CestujiciDAO extends BaseDAO<Cestujici> {

    public CestujiciDAO(EntityManager em) {
        super(Cestujici.class, em);
    }

    public Cestujici findBySeatNumber(String seatNumber) {
        return entityManager.createQuery(
                        "SELECT c FROM Cestujici c WHERE c.cisloSedadla = :seat", Cestujici.class)
                .setParameter("seat", seatNumber)
                .setMaxResults(1)
                .getSingleResult();
    }
}