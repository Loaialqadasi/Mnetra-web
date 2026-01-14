package com.mentra.dao;

import com.mentra.model.ChatbotConversation;
import java.util.List;

public interface ChatbotConversationDAO extends BaseDAO<ChatbotConversation, Long> {
    
    /**
     * Find conversations by user
     * @param userId the user ID
     * @return list of conversations for the user
     */
    List<ChatbotConversation> findByUserId(Long userId);
    
    /**
     * Find active conversations
     * @return list of active conversations
     */
    List<ChatbotConversation> findActiveConversations();
    
    /**
     * Find conversation by session ID
     * @param sessionId the session ID
     * @return conversation if found, null otherwise
     */
    ChatbotConversation findBySessionId(String sessionId);
    
    /**
     * Find conversation with messages
     * @param conversationId the conversation ID
     * @return conversation with messages loaded
     */
    ChatbotConversation findWithMessages(Long conversationId);
    
    /**
     * Get conversation statistics
     * @return conversation statistics
     */
    List<Object[]> getConversationStatistics();
}