package taskmanagementsystem;

import java.time.LocalDate;

public class Task {
    private int id;
    private String title;
    private String status;
    private String addedBy;
    private LocalDate creationDate;

    public Task(int id, String title, String status, String addedBy, LocalDate creationDate) {
        this.id = id;
        this.title = title;
        this.status = status.toLowerCase();
        this.addedBy = addedBy;
        this.creationDate = creationDate;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }

    public String getAddedBy() {
        return addedBy;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public String toCsvLine() {
        return id + "," + title + "," + status + "," + addedBy + "," + creationDate;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Title: " + title +
                " | Status: " + status +
                " | Added By: " + addedBy +
                " | Date: " + creationDate;
    }
}