package taskmanagementsystem;

import java.util.*;
import java.util.stream.Collectors;

public class TaskAnalyzer {

    public static List<String> getTitlesByUserSortedById(List<Task> tasks, String user) {
        return tasks.stream()
                .filter(t -> t.getAddedBy().equalsIgnoreCase(user))
                .sorted(Comparator.comparingInt(Task::getId))
                .map(Task::getTitle)
                .collect(Collectors.toList());
    }

    public static List<Task> getEarliestFourTasks(List<Task> tasks) {
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getCreationDate))
                .limit(4)
                .collect(Collectors.toList());
    }

    public static List<Task> getTasksStartWithAAndSevenLetters(List<Task> tasks) {
        return tasks.stream()
                .filter(t -> {
                    String title = t.getTitle().trim().toLowerCase();
                    return title.startsWith("a") && title.length() == 7;
                })
                .collect(Collectors.toList());
    }

    public static String getMostActiveContributor(List<Task> tasks) {
        if (tasks.isEmpty()) return "No tasks";

        return tasks.stream()
                .collect(Collectors.groupingBy(Task::getAddedBy, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(e -> e.getKey() + " (" + e.getValue() + " tasks)")
                .orElse("No tasks");
    }

    public static long countByStatus(List<Task> tasks, String status) {
        return tasks.stream()
                .filter(t -> t.getStatus().equalsIgnoreCase(status))
                .count();
    }

    public static long countByUser(List<Task> tasks, String user) {
        return tasks.stream()
                .filter(t -> t.getAddedBy().equalsIgnoreCase(user))
                .count();
    }
}