package com.toolslending.repository;

import com.toolslending.model.Loan;
import com.toolslending.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LoanRepository {


    public void lendTool(int memberId, int toolId, LocalDate dueDate) {

        String sql = "INSERT INTO loans (member_id, tool_id, loan_date, due_date, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, memberId);
            pstmt.setInt(2, toolId);
            pstmt.setDate(3, java.sql.Date.valueOf(LocalDate.now()));
            pstmt.setDate(4, java.sql.Date.valueOf(dueDate));
            pstmt.setString(5, "LENT");

            pstmt.executeUpdate();

            System.out.println("Tool lent successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void returnTool(int loanId, double fine) {

        String sql = "UPDATE loans SET actual_return_date = ?, fine_amount = ?, status = ? WHERE loan_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDate(1, java.sql.Date.valueOf(LocalDate.now()));
            pstmt.setDouble(2, fine);
            pstmt.setString(3, "RETURNED");
            pstmt.setInt(4, loanId);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Tool returned successfully!");
            } else {
                System.out.println("Loan not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public Loan getLoanById(int loanId) {

        String sql = "SELECT * FROM loans WHERE loan_id = ?";
        Loan loan = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, loanId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                loan = new Loan();
                loan.setLoanId(rs.getInt("loan_id"));
                loan.setMemberId(rs.getInt("member_id"));
                loan.setToolId(rs.getInt("tool_id"));
                loan.setLoanDate(rs.getDate("loan_date").toLocalDate());
                loan.setDueDate(rs.getDate("due_date").toLocalDate());

                if (rs.getDate("actual_return_date") != null) {
                    loan.setActualReturnDate(rs.getDate("actual_return_date").toLocalDate());
                }

                loan.setFineAmount(rs.getDouble("fine_amount"));
                loan.setStatus(rs.getString("status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return loan;
    }


    public List<Loan> getAllLoans() {

        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT * FROM loans";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Loan loan = new Loan();
                loan.setLoanId(rs.getInt("loan_id"));
                loan.setMemberId(rs.getInt("member_id"));
                loan.setToolId(rs.getInt("tool_id"));
                loan.setLoanDate(rs.getDate("loan_date").toLocalDate());
                loan.setDueDate(rs.getDate("due_date").toLocalDate());

                if (rs.getDate("actual_return_date") != null) {
                    loan.setActualReturnDate(rs.getDate("actual_return_date").toLocalDate());
                }

                loan.setFineAmount(rs.getDouble("fine_amount"));
                loan.setStatus(rs.getString("status"));

                loans.add(loan);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return loans;
    }
}
