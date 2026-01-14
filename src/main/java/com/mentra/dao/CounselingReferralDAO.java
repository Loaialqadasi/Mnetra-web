package com.mentra.dao;

import com.mentra.model.CounselingReferral;
import java.util.List;

public interface CounselingReferralDAO extends BaseDAO<CounselingReferral, Long> {
    
    /**
     * Find referrals by user
     * @param userId the user ID
     * @return list of referrals for the user
     */
    List<CounselingReferral> findByUserId(Long userId);
    
    /**
     * Find referrals by status
     * @param status the referral status
     * @return list of referrals with the specified status
     */
    List<CounselingReferral> findByStatus(CounselingReferral.Status status);
    
    /**
     * Find pending referrals
     * @return list of pending referrals
     */
    List<CounselingReferral> findPendingReferrals();
    
    /**
     * Find critical referrals
     * @return list of critical urgency referrals
     */
    List<CounselingReferral> findCriticalReferrals();
    
    /**
     * Find referrals by urgency level
     * @param urgencyLevel the urgency level
     * @return list of referrals with the specified urgency
     */
    List<CounselingReferral> findByUrgencyLevel(CounselingReferral.UrgencyLevel urgencyLevel);
    
    /**
     * Get referral statistics
     * @return referral statistics by status and urgency
     */
    List<Object[]> getReferralStatistics();
}