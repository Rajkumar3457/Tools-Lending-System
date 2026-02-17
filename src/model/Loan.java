package com.toolslending.model;

import java.time.LocalDate;

public class Loan {

    private int loanId;
    private int memberId;
    private int toolId;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate actualReturnDate;
    private double fineAmount;
    private String status;

    // Empty constructor
    public Loan() {}

    // Getters and Setters

    public int getLoanId() {
        return loanId;
    }

    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public int getToolId() {
        return toolId;
    }

    public void setToolId(int toolId) {
        this.toolId = toolId;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDate loanDate) {
        this.loanDate = loanDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getActualReturnDate() {
        return actualReturnDate;
    }

    public void setActualReturnDate(LocalDate actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

    public double getFineAmount() {
        return fineAmount;
    }

    public void setFineAmount(double fineAmount) {
        this.fineAmount = fineAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Loan ID: " + loanId +
                ", Member ID: " + memberId +
                ", Tool ID: " + toolId +
                ", Loan Date:" + loanDate +
                ", Due Date: " + dueDate +
                ", Return Date: " + actualReturnDate +
                ", Fine: ₹" + fineAmount +
                ", Status: " + status;
    }
}
