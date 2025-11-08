

package model;

public class MaintenanceRequest {
    private String name;
    private String issue;

    public MaintenanceRequest(String name, String issue) {
        this.name = name;
        this.issue = issue;
    }

    public String getName() {
        return name;
    }

    public String getIssue() {
        return issue;
    }

    @Override
    public String toString() {
        return name + ": " + issue;
    }
}