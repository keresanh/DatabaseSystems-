package dao;

import entities.Letiste;
import jakarta.persistence.EntityManager;

public class LetisteDAO extends BaseDAO<Letiste> {

    public LetisteDAO(EntityManager entityManager) {
        super(Letiste.class, entityManager);
    }

    public boolean existsByIcaoKod(String icaoKod) {
        Long count = entityManager.createQuery(
                        "SELECT COUNT(l) FROM Letiste l WHERE LOWER(l.icaoKod) = LOWER(:icaoKod)", Long.class)
                .setParameter("icaoKod", icaoKod)
                .getSingleResult();
        return count > 0;
    }

    public long countByCountry(String stat) {
        return entityManager.createQuery(
                        "SELECT COUNT(l) FROM Letiste l WHERE LOWER(l.stat) = LOWER(:stat)", Long.class)
                .setParameter("stat", stat)
                .getSingleResult();
    }
}