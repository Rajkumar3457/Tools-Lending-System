package com.toolslending.controller;

import com.toolslending.model.Loan;
import com.toolslending.service.LoanService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class LoanController {

    private LoanService service = new LoanService();
    private Scanner scanner = new Scanner(System.in);

    public void start() {

        while (true) {

            System.out.println("\n==== LOAN MANAGEMENT ====");
            System.out.println("1. Lend Tool");
            System.out.println("2. Return Tool");
            System.out.println("3. View All Loans");
            System.out.println("4. Back");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    lendTool();
                    break;

                case 2:
                    returnTool();
                    break;

                case 3:
                    viewAllLoans();
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void lendTool() {

        System.out.print("Enter Member ID: ");
        int memberId = scanner.nextInt();

        System.out.print("Enter Tool ID: ");
        int toolId = scanner.nextInt();

        System.out.print("Enter Due Date (YYYY-MM-DD): ");
        scanner.nextLine();
        String dateInput = scanner.nextLine();

        LocalDate dueDate = LocalDate.parse(dateInput);

        service.lendTool(memberId, toolId, dueDate);
    }

    private void returnTool() {

        System.out.print("Enter Loan ID: ");
        int loanId = scanner.nextInt();

        service.returnTool(loanId);
    }

    private void viewAllLoans() {

        List<Loan> loans = service.getAllLoans();

        for (Loan loan : loans) {
            System.out.println(loan);
        }
    }
}
