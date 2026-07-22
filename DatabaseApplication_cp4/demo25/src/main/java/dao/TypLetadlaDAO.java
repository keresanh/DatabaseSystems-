package dao;

import entities.TypLetadla;
import jakarta.persistence.EntityManager;

import java.util.List;

public class TypLetadlaDAO extends BaseDAO<TypLetadla> {

    public TypLetadlaDAO(EntityManager entityManager) {
        super(TypLetadla.class, entityManager);
    }

    public List<TypLetadla> getAllTypyLetadel() {
        return findAll();
    }

    public List<TypLetadla> findByKapacita(int minKapacita) {
        return entityManager.createQuery(
                        "SELECT t FROM TypLetadla t WHERE t.kapacitaCestujicich >= :minKapacita",
                        TypLetadla.class)
                .setParameter("minKapacita", minKapacita)
                .getResultList();
    }
}