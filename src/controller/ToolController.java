package com.toolslending.controller;

import com.toolslending.model.Tool;
import com.toolslending.service.ToolService;

import java.util.List;
import java.util.Scanner;

public class ToolController {

    private ToolService service = new ToolService();
    private Scanner scanner = new Scanner(System.in);

    public void start() {

        while (true) {

            System.out.println("\n==== TOOL MANAGEMENT ====");
            System.out.println("1. Add Tool");
            System.out.println("2. View All Tools");
            System.out.println("3. View Tool By ID");
            System.out.println("4. Update Tool");
            System.out.println("5. Delete Tool");
            System.out.println("6. Back");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    addTool();
                    break;

                case 2:
                    viewAllTools();
                    break;

                case 3:
                    viewToolById();
                    break;

                case 4:
                    updateTool();
                    break;

                case 5:
                    deleteTool();
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void addTool() {

        System.out.print("Tool Name: ");
        String name = scanner.nextLine();

        System.out.print("Category: ");
        String category = scanner.nextLine();

        System.out.print("Condition (Good/Needs Repair/Damaged): ");
        String condition = scanner.nextLine();

        Tool tool = new Tool(name, category, condition);
        service.addTool(tool);
    }

    private void viewAllTools() {

        List<Tool> tools = service.getAllTools();

        for (Tool t : tools) {
            System.out.println(t);
        }
    }

    private void viewToolById() {

        System.out.print("Enter Tool ID: ");
        int id = scanner.nextInt();

        Tool tool = service.getToolById(id);

        if (tool != null) {
            System.out.println(tool);
        } else {
            System.out.println("Tool not found!");
        }
    }

    private void updateTool() {

        System.out.print("Enter Tool ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("New Name: ");
        String name = scanner.nextLine();

        System.out.print("New Category: ");
        String category = scanner.nextLine();

        System.out.print("New Condition: ");
        String condition = scanner.nextLine();

        System.out.print("Availability (AVAILABLE/LENT): ");
        String status = scanner.nextLine();

        Tool tool = new Tool();
        tool.setToolId(id);
        tool.setToolName(name);
        tool.setCategory(category);
        tool.setCondition(condition);
        tool.setAvailabilityStatus(status);

        service.updateTool(tool);
    }

    private void deleteTool() {

        System.out.print("Enter Tool ID to delete: ");
        int id = scanner.nextInt();

        service.deleteTool(id);
    }
}
