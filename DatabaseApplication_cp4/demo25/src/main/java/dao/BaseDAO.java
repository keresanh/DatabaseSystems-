package dao;

import jakarta.persistence.EntityManager;
import java.util.List;

public abstract class BaseDAO<T> {
    protected EntityManager entityManager;
    private final Class<T> entityClass;

    public BaseDAO(Class<T> entityClass, EntityManager entityManager) {
        this.entityClass = entityClass;
        this.entityManager = entityManager;
    }

    public void create(T entity) {
        entityManager.persist(entity);
    }

    public T find(Object id) {
        return entityManager.find(entityClass, id);
    }

    public T update(T entity) {
        return entityManager.merge(entity);
    }

    public void delete(T entity) {
        entityManager.remove(entityManager.contains(entity) ? entity : entityManager.merge(entity));
    }

    public List<T> findAll() {
        return entityManager
                .createQuery("SELECT e FROM " + entityClass.getSimpleName() + " e", entityClass)
                .getResultList();
    }
}