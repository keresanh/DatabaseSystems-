package dao;

import entities.RidiciVez;
import jakarta.persistence.EntityManager;

import java.util.List;

public class RidiciVezDAO extends BaseDAO<RidiciVez> {

    public RidiciVezDAO(EntityManager em) {
        super(RidiciVez.class, em);
    }

    public void updateNazevById(Integer id, String novyNazev) {
        RidiciVez vez = find(id);
        if (vez != null) {
            vez.setNazev(novyNazev);
            update(vez);
        }
    }

    public RidiciVez findByNazev(String nazev) {
        return entityManager.createQuery(
                        "SELECT r FROM RidiciVez r WHERE LOWER(r.nazev) = LOWER(:nazev)", RidiciVez.class)
                .setParameter("nazev", nazev)
                .setMaxResults(1)
                .getSingleResult();
    }

    public List<RidiciVez> findAllWithNazev() {
        return entityManager.createQuery(
                "SELECT r FROM RidiciVez r WHERE r.nazev IS NOT NULL",
                RidiciVez.class
        ).getResultList();
    }
}