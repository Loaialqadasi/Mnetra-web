package com.mentra.dao;

import com.mentra.model.User;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class UserDAOImpl extends BaseDAOImpl<User, Long> implements UserDAO {
    
    @Override
    public User findByUsername(String username) {
        String hql = "FROM User u WHERE u.username = :username AND u.isActive = true";
        Query<User> query = getCurrentSession().createQuery(hql, User.class);
        query.setParameter("username", username);
        return query.uniqueResult();
    }
    
    @Override
    public User findByEmail(String email) {
        String hql = "FROM User u WHERE u.email = :email AND u.isActive = true";
        Query<User> query = getCurrentSession().createQuery(hql, User.class);
        query.setParameter("email", email);
        return query.uniqueResult();
    }
    
    @Override
    public boolean existsByUsername(String username) {
        String hql = "SELECT COUNT(u) FROM User u WHERE u.username = :username";
        Query<Long> query = getCurrentSession().createQuery(hql, Long.class);
        query.setParameter("username", username);
        return query.getSingleResult() > 0;
    }
    
    @Override
    public boolean existsByEmail(String email) {
        String hql = "SELECT COUNT(u) FROM User u WHERE u.email = :email";
        Query<Long> query = getCurrentSession().createQuery(hql, Long.class);
        query.setParameter("email", email);
        return query.getSingleResult() > 0;
    }
    
    @Override
    public List<User> findByRole(User.Role role) {
        String hql = "FROM User u WHERE u.role = :role AND u.isActive = true ORDER BY u.firstName, u.lastName";
        Query<User> query = getCurrentSession().createQuery(hql, User.class);
        query.setParameter("role", role);
        return query.getResultList();
    }
    
    @Override
    public List<User> findActiveUsers() {
        String hql = "FROM User u WHERE u.isActive = true ORDER BY u.createdAt DESC";
        Query<User> query = getCurrentSession().createQuery(hql, User.class);
        return query.getResultList();
    }
    
    @Override
    public void updateLastLogin(Long userId) {
        String hql = "UPDATE User u SET u.updatedAt = :now WHERE u.userId = :userId";
        Query<?> query = getCurrentSession().createQuery(hql);
        query.setParameter("now", LocalDateTime.now());
        query.setParameter("userId", userId);
        query.executeUpdate();
    }
    
    @Override
    public List<User> searchUsers(String searchTerm) {
        String hql = "FROM User u WHERE u.isActive = true AND " +
                    "(LOWER(u.firstName) LIKE LOWER(:searchTerm) OR " +
                    "LOWER(u.lastName) LIKE LOWER(:searchTerm) OR " +
                    "LOWER(u.email) LIKE LOWER(:searchTerm) OR " +
                    "LOWER(u.username) LIKE LOWER(:searchTerm)) " +
                    "ORDER BY u.firstName, u.lastName";
        Query<User> query = getCurrentSession().createQuery(hql, User.class);
        query.setParameter("searchTerm", "%" + searchTerm + "%");
        return query.getResultList();
    }
    
    @Override
    public List<Object[]> getUserStatistics() {
        String hql = "SELECT u.role, COUNT(u) FROM User u WHERE u.isActive = true GROUP BY u.role";
        Query<Object[]> query = getCurrentSession().createQuery(hql, Object[].class);
        return query.getResultList();
    }
}