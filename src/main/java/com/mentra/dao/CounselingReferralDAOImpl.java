package com.mentra.dao;

import com.mentra.model.CounselingReferral;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CounselingReferralDAOImpl extends BaseDAOImpl<CounselingReferral, Long> implements CounselingReferralDAO {
    
    @Override
    public List<CounselingReferral> findByUserId(Long userId) {
        String hql = "FROM CounselingReferral cr WHERE cr.user.userId = :userId ORDER BY cr.createdAt DESC";
        Query<CounselingReferral> query = getCurrentSession().createQuery(hql, CounselingReferral.class);
        query.setParameter("userId", userId);
        return query.getResultList();
    }
    
    @Override
    public List<CounselingReferral> findByStatus(CounselingReferral.Status status) {
        String hql = "FROM CounselingReferral cr WHERE cr.status = :status ORDER BY cr.urgencyLevel DESC, cr.createdAt ASC";
        Query<CounselingReferral> query = getCurrentSession().createQuery(hql, CounselingReferral.class);
        query.setParameter("status", status);
        return query.getResultList();
    }
    
    @Override
    public List<CounselingReferral> findPendingReferrals() {
        String hql = "FROM CounselingReferral cr WHERE cr.status = :status ORDER BY cr.urgencyLevel DESC, cr.createdAt ASC";
        Query<CounselingReferral> query = getCurrentSession().createQuery(hql, CounselingReferral.class);
        query.setParameter("status", CounselingReferral.Status.PENDING);
        return query.getResultList();
    }
    
    @Override
    public List<CounselingReferral> findCriticalReferrals() {
        String hql = "FROM CounselingReferral cr WHERE cr.urgencyLevel = :urgencyLevel ORDER BY cr.createdAt ASC";
        Query<CounselingReferral> query = getCurrentSession().createQuery(hql, CounselingReferral.class);
        query.setParameter("urgencyLevel", CounselingReferral.UrgencyLevel.CRITICAL);
        return query.getResultList();
    }
    
    @Override
    public List<CounselingReferral> findByUrgencyLevel(CounselingReferral.UrgencyLevel urgencyLevel) {
        String hql = "FROM CounselingReferral cr WHERE cr.urgencyLevel = :urgencyLevel ORDER BY cr.createdAt DESC";
        Query<CounselingReferral> query = getCurrentSession().createQuery(hql, CounselingReferral.class);
        query.setParameter("urgencyLevel", urgencyLevel);
        return query.getResultList();
    }
    
    @Override
    public List<Object[]> getReferralStatistics() {
        String hql = "SELECT cr.status, cr.urgencyLevel, COUNT(cr) " +
                    "FROM CounselingReferral cr " +
                    "GROUP BY cr.status, cr.urgencyLevel " +
                    "ORDER BY cr.status, cr.urgencyLevel";
        Query<Object[]> query = getCurrentSession().createQuery(hql, Object[].class);
        return query.getResultList();
    }
}