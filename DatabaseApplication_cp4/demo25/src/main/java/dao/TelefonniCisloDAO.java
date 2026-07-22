package dao;

import entities.LeteckaLinka;
import entities.TelefonniCislo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;

public class TelefonniCisloDAO extends BaseDAO<TelefonniCislo> {

    public TelefonniCisloDAO(EntityManager entityManager) {
        super(TelefonniCislo.class, entityManager);
    }


    public void createTelefonniCislo(String cislo) {
        TelefonniCislo telefonniCislo = new TelefonniCislo();
        telefonniCislo.setTelefonniCislo(cislo);
        create(telefonniCislo);
    }

    public TelefonniCislo findByCislo(String cislo) {
        try {
            return entityManager.createQuery(
                            "SELECT t FROM TelefonniCislo t WHERE t.telefonniCislo = :cislo",
                            TelefonniCislo.class)
                    .setParameter("cislo", cislo)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
