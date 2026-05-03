package service;

import model.Issue;
import model.User;

public class IssueService {

    public static void addIssue(String desc, User user) {

        if (desc == null || desc.trim().isEmpty() || user == null) {
            return;
        }

        int id = DataStore.issues.size() + 1;

        Issue i = new Issue(id, desc, user.name);

        DataStore.issues.add(i);

        CSVStorage.save();
    }
}