package com.toolslending.model;

public class Tool {

    private int toolId;
    private String toolName;
    private String category;
    private String condition;
    private String availabilityStatus;

    public Tool() {
    }

    public Tool(String toolName, String category, String condition) {
        this.toolName = toolName;
        this.category = category;
        this.condition = condition;
        this.availabilityStatus = "AVAILABLE";
    }

    // Getters and Setters

    public int getToolId() {
        return toolId;
    }

    public void setToolId(int toolId) {
        this.toolId = toolId;
    }

    public String getToolName() {
        return toolName;
    }

    public void setToolName(String toolName) {
        this.toolName = toolName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    @Override
    public String toString() {
        return "Tool{" +
                "toolId=" + toolId +
                ", toolName='" + toolName + '\'' +
                ", category='" + category + '\'' +
                ", condition='" + condition + '\'' +
                ", availabilityStatus='" + availabilityStatus + '\'' +
                '}';
    }
}
