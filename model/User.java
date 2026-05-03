package model;

public class User {

    public int id;
    public String name;
    public String username;
    public String password;
    public String role;

    public User(int id, String name, String username, String password, String role) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public boolean isAdmin() {
        return role.equals("Admin");
    }

    public boolean isTechnician() {
        return role.equals("Technician");
    }

    public boolean isITStaff() {
        return role.equals("ITStaff");
    }

    public boolean canReportIssue() {
        return role.equals("Student") || role.equals("Teacher");
    }
}