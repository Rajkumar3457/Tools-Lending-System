package com.toolslending.controller;

import com.toolslending.model.Member;
import com.toolslending.service.MemberService;

import java.util.List;
import java.util.Scanner;

public class MemberController {

    private MemberService service = new MemberService();
    private Scanner scanner = new Scanner(System.in);

    public void start() {

        while (true) {

            System.out.println("\n==== MEMBER MANAGEMENT ====");
            System.out.println("1. Add Member");
            System.out.println("2. View All Members");
            System.out.println("3. View Member By ID");
            System.out.println("4. Update Member");
            System.out.println("5. Delete Member");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    addMember();
                    break;

                case 2:
                    viewAllMembers();
                    break;

                case 3:
                    viewMemberById();
                    break;

                case 4:
                    updateMember();
                    break;

                case 5:
                    deleteMember();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void addMember() {

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Phone (10 digits): ");
        String phone = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Address: ");
        String address = scanner.nextLine();

        Member member = new Member(name, phone, email, address);
        service.addMember(member);
    }

    private void viewAllMembers() {

        List<Member> members = service.getAllMembers();

        for (Member m : members) {
            System.out.println(m);
        }
    }

    private void viewMemberById() {

        System.out.print("Enter Member ID: ");
        int id = scanner.nextInt();

        Member member = service.getMemberById(id);

        if (member != null) {
            System.out.println(member);
        } else {
            System.out.println("Member not found!");
        }
    }

    private void updateMember() {

        System.out.print("Enter Member ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("New Name: ");
        String name = scanner.nextLine();

        System.out.print("New Phone: ");
        String phone = scanner.nextLine();

        System.out.print("New Email: ");
        String email = scanner.nextLine();

        System.out.print("New Address: ");
        String address = scanner.nextLine();

        Member member = new Member();
        member.setMemberId(id);
        member.setName(name);
        member.setPhoneNumber(phone);
        member.setEmail(email);
        member.setAddress(address);

        service.updateMember(member);
    }

    private void deleteMember() {

        System.out.print("Enter Member ID to delete: ");
        int id = scanner.nextInt();

        service.deleteMember(id);
    }
}
