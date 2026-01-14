package com.mentra.dao;

import com.mentra.model.ChatbotConversation;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ChatbotConversationDAOImpl extends BaseDAOImpl<ChatbotConversation, Long> implements ChatbotConversationDAO {
    
    @Override
    public List<ChatbotConversation> findByUserId(Long userId) {
        String hql = "FROM ChatbotConversation cc WHERE cc.user.userId = :userId ORDER BY cc.startedAt DESC";
        Query<ChatbotConversation> query = getCurrentSession().createQuery(hql, ChatbotConversation.class);
        query.setParameter("userId", userId);
        return query.getResultList();
    }
    
    @Override
    public List<ChatbotConversation> findActiveConversations() {
        String hql = "FROM ChatbotConversation cc WHERE cc.isActive = true ORDER BY cc.startedAt DESC";
        Query<ChatbotConversation> query = getCurrentSession().createQuery(hql, ChatbotConversation.class);
        return query.getResultList();
    }
    
    @Override
    public ChatbotConversation findBySessionId(String sessionId) {
        String hql = "FROM ChatbotConversation cc WHERE cc.sessionId = :sessionId";
        Query<ChatbotConversation> query = getCurrentSession().createQuery(hql, ChatbotConversation.class);
        query.setParameter("sessionId", sessionId);
        return query.uniqueResult();
    }
    
    @Override
    public ChatbotConversation findWithMessages(Long conversationId) {
        String hql = "FROM ChatbotConversation cc LEFT JOIN FETCH cc.messages WHERE cc.conversationId = :conversationId";
        Query<ChatbotConversation> query = getCurrentSession().createQuery(hql, ChatbotConversation.class);
        query.setParameter("conversationId", conversationId);
        return query.uniqueResult();
    }
    
    @Override
    public List<Object[]> getConversationStatistics() {
        String hql = "SELECT DATE(cc.startedAt), COUNT(cc), AVG(cc.totalMessages), AVG(cc.satisfactionRating) " +
                    "FROM ChatbotConversation cc " +
                    "WHERE cc.satisfactionRating IS NOT NULL " +
                    "GROUP BY DATE(cc.startedAt) " +
                    "ORDER BY DATE(cc.startedAt) DESC";
        Query<Object[]> query = getCurrentSession().createQuery(hql, Object[].class);
        return query.getResultList();
    }
}