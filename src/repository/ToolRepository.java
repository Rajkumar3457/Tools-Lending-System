package com.toolslending.repository;

import com.toolslending.model.Tool;
import com.toolslending.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ToolRepository {


    public void addTool(Tool tool) {

        String sql = "INSERT INTO tools (tool_name, category, condition, availability_status) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, tool.getToolName());
            pstmt.setString(2, tool.getCategory());
            pstmt.setString(3, tool.getCondition());
            pstmt.setString(4, tool.getAvailabilityStatus());

            pstmt.executeUpdate();

            System.out.println("Tool added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public List<Tool> getAllTools() {

        List<Tool> tools = new ArrayList<>();
        String sql = "SELECT * FROM tools";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Tool tool = new Tool();
                tool.setToolId(rs.getInt("tool_id"));
                tool.setToolName(rs.getString("tool_name"));
                tool.setCategory(rs.getString("category"));
                tool.setCondition(rs.getString("condition"));
                tool.setAvailabilityStatus(rs.getString("availability_status"));

                tools.add(tool);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return tools;
    }


    public Tool getToolById(int id) {

        String sql = "SELECT * FROM tools WHERE tool_id = ?";
        Tool tool = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                tool = new Tool();
                tool.setToolId(rs.getInt("tool_id"));
                tool.setToolName(rs.getString("tool_name"));
                tool.setCategory(rs.getString("category"));
                tool.setCondition(rs.getString("condition"));
                tool.setAvailabilityStatus(rs.getString("availability_status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return tool;
    }


    public void updateTool(Tool tool) {

        String sql = "UPDATE tools SET tool_name = ?, category = ?, condition = ?, availability_status = ? WHERE tool_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, tool.getToolName());
            pstmt.setString(2, tool.getCategory());
            pstmt.setString(3, tool.getCondition());
            pstmt.setString(4, tool.getAvailabilityStatus());
            pstmt.setInt(5, tool.getToolId());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Tool updated successfully!");
            } else {
                System.out.println("Tool not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void deleteTool(int id) {

        String sql = "DELETE FROM tools WHERE tool_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Tool deleted successfully!");
            } else {
                System.out.println("Tool not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
