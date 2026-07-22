package dao;

import entities.Let;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

public class LetDAO extends BaseDAO<Let> {

    public LetDAO(EntityManager entityManager) {
        super(Let.class, entityManager);
    }

    public Let findByPalubniCislo(String cislo) {
        try {
            return entityManager.createQuery(
                            "SELECT l FROM Let l WHERE l.palubniCislo = :cislo", Let.class)
                    .setParameter("cislo", cislo)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public void deleteById(Integer id) {
        Let let = find(id);
        if (let != null) {
            delete(let);
        }
    }
}