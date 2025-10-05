package com.example.studentmanagmentsys;

public class StudentGroup {
    private int groupId;
    private String groupName;
    private String description;
    private String color;

    public StudentGroup() {}

    public StudentGroup(int groupId, String groupName, String description, String color) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.description = description;
        this.color = color;
    }

    // Getters and Setters
    public int getGroupId() {
        return groupId;
    }

    public void setGroupId(int groupId) {
        this.groupId = groupId;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return groupName;
    }
}
