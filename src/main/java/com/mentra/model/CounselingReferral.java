package com.mentra.model;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "counseling_referrals")
public class CounselingReferral {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "referral_id")
    private Long referralId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "screening_result_id")
    private UserScreeningResult screeningResult;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "referral_type", nullable = false)
    private ReferralType referralType;
    
    @NotBlank(message = "Reason is required")
    @Column(name = "reason", nullable = false, columnDefinition = "TEXT")
    private String reason;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "urgency_level", nullable = false)
    private UrgencyLevel urgencyLevel;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "preferred_contact_method")
    private ContactMethod preferredContactMethod = ContactMethod.EMAIL;
    
    @Column(name = "preferred_time")
    private String preferredTime;
    
    @Column(name = "additional_notes", columnDefinition = "TEXT")
    private String additionalNotes;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status = Status.PENDING;
    
    @Column(name = "psycare_reference_id")
    private String psycareReferenceId;
    
    @Column(name = "counselor_assigned")
    private String counselorAssigned;
    
    @Column(name = "appointment_date")
    private LocalDateTime appointmentDate;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Enums
    public enum ReferralType {
        EMERGENCY, URGENT, ROUTINE, FOLLOW_UP
    }
    
    public enum UrgencyLevel {
        LOW, MEDIUM, HIGH, CRITICAL
    }
    
    public enum ContactMethod {
        EMAIL, PHONE, IN_PERSON, VIDEO_CALL
    }
    
    public enum Status {
        PENDING, CONTACTED, SCHEDULED, COMPLETED, CANCELLED
    }
    
    // Constructors
    public CounselingReferral() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public CounselingReferral(User user, ReferralType referralType, String reason, UrgencyLevel urgencyLevel) {
        this();
        this.user = user;
        this.referralType = referralType;
        this.reason = reason;
        this.urgencyLevel = urgencyLevel;
    }
    
    // Lifecycle callbacks
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getReferralId() {
        return referralId;
    }
    
    public void setReferralId(Long referralId) {
        this.referralId = referralId;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public UserScreeningResult getScreeningResult() {
        return screeningResult;
    }
    
    public void setScreeningResult(UserScreeningResult screeningResult) {
        this.screeningResult = screeningResult;
    }
    
    public ReferralType getReferralType() {
        return referralType;
    }
    
    public void setReferralType(ReferralType referralType) {
        this.referralType = referralType;
    }
    
    public String getReason() {
        return reason;
    }
    
    public void setReason(String reason) {
        this.reason = reason;
    }
    
    public UrgencyLevel getUrgencyLevel() {
        return urgencyLevel;
    }
    
    public void setUrgencyLevel(UrgencyLevel urgencyLevel) {
        this.urgencyLevel = urgencyLevel;
    }
    
    public ContactMethod getPreferredContactMethod() {
        return preferredContactMethod;
    }
    
    public void setPreferredContactMethod(ContactMethod preferredContactMethod) {
        this.preferredContactMethod = preferredContactMethod;
    }
    
    public String getPreferredTime() {
        return preferredTime;
    }
    
    public void setPreferredTime(String preferredTime) {
        this.preferredTime = preferredTime;
    }
    
    public String getAdditionalNotes() {
        return additionalNotes;
    }
    
    public void setAdditionalNotes(String additionalNotes) {
        this.additionalNotes = additionalNotes;
    }
    
    public Status getStatus() {
        return status;
    }
    
    public void setStatus(Status status) {
        this.status = status;
    }
    
    public String getPsycareReferenceId() {
        return psycareReferenceId;
    }
    
    public void setPsycareReferenceId(String psycareReferenceId) {
        this.psycareReferenceId = psycareReferenceId;
    }
    
    public String getCounselorAssigned() {
        return counselorAssigned;
    }
    
    public void setCounselorAssigned(String counselorAssigned) {
        this.counselorAssigned = counselorAssigned;
    }
    
    public LocalDateTime getAppointmentDate() {
        return appointmentDate;
    }
    
    public void setAppointmentDate(LocalDateTime appointmentDate) {
        this.appointmentDate = appointmentDate;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    // Utility methods
    public boolean isPending() {
        return Status.PENDING.equals(this.status);
    }
    
    public boolean isCompleted() {
        return Status.COMPLETED.equals(this.status);
    }
    
    public boolean isCritical() {
        return UrgencyLevel.CRITICAL.equals(this.urgencyLevel);
    }
    
    @Override
    public String toString() {
        return "CounselingReferral{" +
                "referralId=" + referralId +
                ", referralType=" + referralType +
                ", urgencyLevel=" + urgencyLevel +
                ", status=" + status +
                ", createdAt=" + createdAt +
                '}';
    }
}