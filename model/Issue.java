package model;

public class Issue {

    public int id;
    public String description;
    public String status;
    public String reportedBy;
    public String assignedTo;

    public Issue(int id, String description, String user) {
        this.id = id;
        this.description = description;
        this.reportedBy = user;
        this.status = "Pending";
        this.assignedTo = "Not Assigned";
    }

    public void assign(String technician) {
        this.assignedTo = technician;
        this.status = "Assigned";
    }

    public void startWork() {
        if (status.equals("Assigned")) {
            this.status = "In Progress";
        }
    }

    public void resolve() {
        if (status.equals("In Progress")) {
            this.status = "Resolved";
        }
    }
}