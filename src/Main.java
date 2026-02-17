package com.toolslending;

import com.toolslending.controller.MemberController;
import com.toolslending.controller.ToolController;
import com.toolslending.controller.LoanController;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        MemberController memberController = new MemberController();
        ToolController toolController = new ToolController();
        LoanController loanController = new LoanController();

        while (true) {

            System.out.println("\n==== TOOLS LENDING SYSTEM ====");
            System.out.println("1. Member Management");
            System.out.println("2. Tool Management");
            System.out.println("3. Loan Management");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    memberController.start();
                    break;

                case 2:
                    toolController.start();
                    break;

                case 3:
                    loanController.start();
                    break;

                case 4:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
