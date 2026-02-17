package com.toolslending.service;

import com.toolslending.model.Loan;
import com.toolslending.model.Tool;
import com.toolslending.repository.LoanRepository;
import com.toolslending.repository.ToolRepository;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class LoanService {

    private LoanRepository loanRepository = new LoanRepository();
    private ToolRepository toolRepository = new ToolRepository();


    public void lendTool(int memberId, int toolId, LocalDate dueDate) {

        Tool tool = toolRepository.getToolById(toolId);

        if (tool == null) {
            System.out.println("Tool not found!");
            return;
        }

        if (!tool.getAvailabilityStatus().equalsIgnoreCase("AVAILABLE")) {
            System.out.println("Tool is not available!");
            return;
        }

        // Insert loan
        loanRepository.lendTool(memberId, toolId, dueDate);

        // Update tool status
        tool.setAvailabilityStatus("LENT");
        toolRepository.updateTool(tool);
    }


    public void returnTool(int loanId) {

        Loan loan = loanRepository.getLoanById(loanId);

        if (loan == null) {
            System.out.println("Loan not found!");
            return;
        }

        LocalDate today = LocalDate.now();
        LocalDate dueDate = loan.getDueDate();

        double fine = 0;

        if (today.isAfter(dueDate)) {

            long daysLate = ChronoUnit.DAYS.between(dueDate, today);
            fine = daysLate * 50;   // ₹50 per day

            System.out.println("Late by " + daysLate + " days.");
            System.out.println("Fine Amount: ₹" + fine);
        }

        // Update loan
        loanRepository.returnTool(loanId, fine);

        // Update tool status
        Tool tool = toolRepository.getToolById(loan.getToolId());
        tool.setAvailabilityStatus("AVAILABLE");
        toolRepository.updateTool(tool);
    }


    public List<Loan> getAllLoans() {
        return loanRepository.getAllLoans();
    }
}
