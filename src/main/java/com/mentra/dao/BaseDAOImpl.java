package com.mentra.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.util.List;

@Transactional
public abstract class BaseDAOImpl<T, ID extends Serializable> implements BaseDAO<T, ID> {

    @Autowired
    protected SessionFactory sessionFactory;

    private Class<T> entityClass;

    @SuppressWarnings("unchecked")
    public BaseDAOImpl() {
        this.entityClass = (Class<T>) ((ParameterizedType) getClass()
                .getGenericSuperclass()).getActualTypeArguments()[0];
    }

    protected Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public T save(T entity) {
        getCurrentSession().save(entity);
        return entity;
    }

    @Override
    public T findById(ID id) {
        return getCurrentSession().get(entityClass, id);
    }

    @Override
    public List<T> findAll() {
        String hql = "FROM " + entityClass.getSimpleName();
        Query<T> query = getCurrentSession().createQuery(hql, entityClass);
        return query.getResultList();
    }

    @Override
    public T update(T entity) {
        getCurrentSession().update(entity);
        return entity;
    }

    @Override
    public void deleteById(ID id) {
        T entity = findById(id);
        if (entity != null) {
            getCurrentSession().delete(entity);
        }
    }

    @Override
    public void delete(T entity) {
        getCurrentSession().delete(entity);
    }

    @Override
    public boolean existsById(ID id) {
        return findById(id) != null;
    }

    @Override
    public long count() {
        String hql = "SELECT COUNT(*) FROM " + entityClass.getSimpleName();
        Query<Long> query = getCurrentSession().createQuery(hql, Long.class);
        return query.getSingleResult();
    }

    // Utility method for creating queries
    protected Query<T> createQuery(String hql) {
        return getCurrentSession().createQuery(hql, entityClass);
    }

    // Utility method for creating named queries
    protected Query<T> createNamedQuery(String queryName) {
        return getCurrentSession().createNamedQuery(queryName, entityClass);
    }
}
