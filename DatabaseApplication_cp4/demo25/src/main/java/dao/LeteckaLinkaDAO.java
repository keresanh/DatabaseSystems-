package dao;

import entities.LeteckaLinka;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

public class LeteckaLinkaDAO extends BaseDAO<LeteckaLinka> {

    public LeteckaLinkaDAO(EntityManager entityManager) {
        super(LeteckaLinka.class, entityManager);
    }

    public void createNewLinka(String nazev, String stat, String iataKod) {
        LeteckaLinka linka = new LeteckaLinka();
        linka.setNazev(nazev);
        linka.setStat(stat);
        linka.setIataKod(iataKod);
        create(linka);
    }

    public void updateLinkaStat(LeteckaLinka linka, String newStat) {
        linka.setStat(newStat);
        update(linka);
    }

    public LeteckaLinka findByIataKod(String iataKod) {
        try {
            return entityManager.createQuery(
                            "SELECT l FROM LeteckaLinka l WHERE l.iataKod = :iata", LeteckaLinka.class)
                    .setParameter("iata", iataKod)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}