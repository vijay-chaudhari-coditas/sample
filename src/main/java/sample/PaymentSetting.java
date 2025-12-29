package sample;

import javax.persistence.*;
import java.time.LocalDateTime;

public class PaymentSetting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "workspace_slug")
    private String workspaceSlug;

    @Column(name = "account_id")
    private Long accountId;

    @Column(name = "no_of_days")
    private int noOfDays;

    @Column(name = "starting_dat")
    private int startingDay;

    @Column(name = "ending_day")
    private int endingDay;

    @Column(name = "transaction_type")
    @Enumerated(EnumType.STRING)
    private String transactionType;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public PaymentSetting() {
    }

    public PaymentSetting(Long id, String workspaceSlug, Long accountId, int noOfDays, int startingDay, int endingDay, String transactionType) {
        this.id = id;
        this.workspaceSlug = workspaceSlug;
        this.accountId = accountId;
        this.noOfDays = noOfDays;
        this.startingDay = startingDay;
        this.endingDay = endingDay;
        this.transactionType = transactionType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWorkspaceSlug() {
        return workspaceSlug;
    }

    public void setWorkspaceSlug(String workspaceSlug) {
        this.workspaceSlug = workspaceSlug;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public int getNoOfDays() {
        return noOfDays;
    }

    public void setNoOfDays(int noOfDays) {
        this.noOfDays = noOfDays;
    }

    public int getStartingDay() {
        return startingDay;
    }

    public void setStartingDay(int startingDay) {
        this.startingDay = startingDay;
    }

    public int getEndingDay() {
        return endingDay;
    }

    public void setEndingDay(int endingDay) {
        this.endingDay = endingDay;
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

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }
}