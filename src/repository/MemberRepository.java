package com.toolslending.repository;

import com.toolslending.model.Member;
import com.toolslending.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MemberRepository {


    public void addMember(Member member) {

        String sql = "INSERT INTO members (name, phone_number, email, address) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, member.getName());
            pstmt.setString(2, member.getPhoneNumber());
            pstmt.setString(3, member.getEmail());
            pstmt.setString(4, member.getAddress());

            pstmt.executeUpdate();

            System.out.println("Member added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public List<Member> getAllMembers() {

        List<Member> members = new ArrayList<>();
        String sql = "SELECT * FROM members";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Member member = new Member();
                member.setMemberId(rs.getInt("member_id"));
                member.setName(rs.getString("name"));
                member.setPhoneNumber(rs.getString("phone_number"));
                member.setEmail(rs.getString("email"));
                member.setAddress(rs.getString("address"));
                member.setMembershipDate(
                        rs.getDate("membership_date").toLocalDate()
                );

                members.add(member);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return members;
    }


    public Member getMemberById(int id) {

        String sql = "SELECT * FROM members WHERE member_id = ?";
        Member member = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                member = new Member();
                member.setMemberId(rs.getInt("member_id"));
                member.setName(rs.getString("name"));
                member.setPhoneNumber(rs.getString("phone_number"));
                member.setEmail(rs.getString("email"));
                member.setAddress(rs.getString("address"));
                member.setMembershipDate(
                        rs.getDate("membership_date").toLocalDate()
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return member;
    }


    public void updateMember(Member member) {

        String sql = "UPDATE members SET name = ?, phone_number = ?, email = ?, address = ? WHERE member_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, member.getName());
            pstmt.setString(2, member.getPhoneNumber());
            pstmt.setString(3, member.getEmail());
            pstmt.setString(4, member.getAddress());
            pstmt.setInt(5, member.getMemberId());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Member updated successfully!");
            } else {
                System.out.println("Member not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void deleteMember(int id) {

        String sql = "DELETE FROM members WHERE member_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Member deleted successfully!");
            } else {
                System.out.println("Member not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
