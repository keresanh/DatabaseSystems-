package dao;

import entities.Poloha;
import entities.PolohaId;
import jakarta.persistence.EntityManager;

import java.util.List;

public class PolohaDAO extends BaseDAO<Poloha> {

    public PolohaDAO(EntityManager entityManager) {
        super(Poloha.class, entityManager);
    }

    public List<Poloha> findByLetId(Integer letId) {
        return entityManager.createQuery(
                        "SELECT p FROM Poloha p WHERE p.id.idLet = :letId ORDER BY p.id.cas", Poloha.class)
                .setParameter("letId", letId)
                .getResultList();
    }

    public Poloha findLatestPoloha(Integer letId) {
        return entityManager.createQuery(
                        "SELECT p FROM Poloha p WHERE p.id.idLet = :letId ORDER BY p.id.cas DESC", Poloha.class)
                .setParameter("letId", letId)
                .setMaxResults(1)
                .getSingleResult();
    }
}