package dao;

import entities.Posadka;
import jakarta.persistence.EntityManager;

public class PosadkaDAO extends BaseDAO<Posadka> {

    public PosadkaDAO(EntityManager em) {
        super(Posadka.class, em);
    }

    public Posadka findByPozice(String pozice) {
        return entityManager.createQuery(
                        "SELECT p FROM Posadka p WHERE p.pracovniPozice = :pozice", Posadka.class)
                .setParameter("pozice", pozice)
                .setMaxResults(1)
                .getSingleResult();
    }
}