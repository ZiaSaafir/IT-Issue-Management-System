package service;

import model.Issue;
import model.User;

import java.util.ArrayList;

public class DataStore {

    public static ArrayList<Issue> issues = new ArrayList<>();
    public static ArrayList<User> users = new ArrayList<>();

    static {

        // USERS
        users.add(new User(1, "Ali", "student1", "123", "Student"));
        users.add(new User(2, "Sara", "teacher1", "123", "Teacher"));
        users.add(new User(3, "Admin", "admin1", "123", "Admin"));
        users.add(new User(4, "Tech", "tech1", "123", "Technician"));
        users.add(new User(5, "IT Staff", "it1", "123", "ITStaff"));

        // IMPORTANT: LOAD CSV FIRST
        CSVStorage.load();

        // ONLY ADD DEFAULT IF CSV IS EMPTY
        if (issues.isEmpty()) {

            issues.add(new Issue(1, "Network issue in lab", "Ali"));
            issues.add(new Issue(2, "PC not starting", "Sara"));
            issues.add(new Issue(3, "Projector not working", "Ali"));
        }
    }
}