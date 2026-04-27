package taskmanagementsystem;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TaskCsvRepository {

    private static final String FILE_NAME = "tasks.csv";

    public List<Task> loadTasks() throws IOException {
        List<Task> tasks = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            file.createNewFile();
            return tasks;
        }

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;

        while ((line = reader.readLine()) != null) {
            if (line.trim().isEmpty()) {
                continue;
            }

            String[] parts = line.split(",", -1);

            if (parts.length == 5) {
                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String title = parts[1].trim();
                    String status = parts[2].trim();
                    String addedBy = parts[3].trim();
                    LocalDate date = LocalDate.parse(parts[4].trim());

                    tasks.add(new Task(id, title, status, addedBy, date));
                } catch (Exception ignored) {
                    // Ignore invalid CSV rows
                }
            }
        }

        reader.close();
        return tasks;
    }

    public void saveTask(Task task) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true));
        writer.write(task.toCsvLine());
        writer.newLine();
        writer.close();
    }
}