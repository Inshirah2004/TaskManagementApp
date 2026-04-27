package taskmanagementsystem;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class TaskManagementApp extends Application {

    private ListView<Task> taskListView;
    private ObservableList<Task> taskObservableList;
    private Label totalTasksLabel;

    private TextField titleField;
    private ComboBox<String> statusComboBox;
    private TextField addedByField;
    private DatePicker datePicker;

    private VBox rootContent;

    private final TaskCsvRepository repository = new TaskCsvRepository();

    @Override
    public void start(Stage stage) {
        taskObservableList = FXCollections.observableArrayList();

        BorderPane root = new BorderPane();
        root.setTop(createMenuBar());

        rootContent = createMainContent();
        root.setCenter(rootContent);

        loadTasksFromFile();

        Scene scene = new Scene(root, 1000, 650);
        stage.setTitle("Task Management System");
        stage.setScene(scene);
        stage.show();
    }

    private VBox createMainContent() {
        VBox mainBox = new VBox(16);
        mainBox.setPadding(new Insets(25));
        mainBox.setStyle("-fx-background-color: linear-gradient(to bottom right, #f8fafc, #e0f2fe);");

        Label title = new Label("Task Management System");
        title.setStyle(
                "-fx-font-size: 30px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #0f172a;"
        );

        Label subtitle = new Label("Manage, organize, and analyze your tasks easily");
        subtitle.setStyle("-fx-font-size: 14px; -fx-text-fill: #64748b;");

        VBox headerBox = new VBox(4, title, subtitle);

        GridPane form = createForm();
        form.setStyle(
                "-fx-background-color: white;" +
                "-fx-padding: 18px;" +
                "-fx-background-radius: 14px;" +
                "-fx-border-radius: 14px;" +
                "-fx-border-color: #e2e8f0;" +
                "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.12), 12, 0, 0, 4);"
        );

        Label listTitle = new Label("All Tasks");
        listTitle.setStyle(
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #1e293b;"
        );

        taskListView = new ListView<>(taskObservableList);
        taskListView.setPrefHeight(280);
        taskListView.setStyle(
                "-fx-background-radius: 14px;" +
                "-fx-border-radius: 14px;" +
                "-fx-border-color: #cbd5e1;" +
                "-fx-font-size: 13px;"
        );

        totalTasksLabel = new Label();
        totalTasksLabel.setStyle(
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #2563eb;"
        );

        updateTotalTasksLabel();

        FlowPane buttonsBox = createAnalysisButtons();
        buttonsBox.setStyle(
                "-fx-background-color: white;" +
                "-fx-padding: 15px;" +
                "-fx-background-radius: 14px;" +
                "-fx-border-radius: 14px;" +
                "-fx-border-color: #e2e8f0;" +
                "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.10), 10, 0, 0, 3);"
        );

        mainBox.getChildren().addAll(
                headerBox,
                form,
                listTitle,
                taskListView,
                totalTasksLabel,
                buttonsBox
        );

        return mainBox;
    }

    private GridPane createForm() {
        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);

        titleField = new TextField();
        titleField.setPromptText("Task title");
        styleTextField(titleField);

        statusComboBox = new ComboBox<>();
        statusComboBox.getItems().addAll("open", "closed");
        statusComboBox.setPromptText("Status");
        statusComboBox.setPrefWidth(180);
        statusComboBox.setStyle(
                "-fx-background-radius: 8px;" +
                "-fx-border-radius: 8px;" +
                "-fx-border-color: #cbd5e1;" +
                "-fx-background-color: white;"
        );

        addedByField = new TextField();
        addedByField.setPromptText("Added by");
        styleTextField(addedByField);

        datePicker = new DatePicker();
        datePicker.setPromptText("Select date");
        datePicker.setPrefWidth(180);
        datePicker.setStyle(
                "-fx-background-radius: 8px;" +
                "-fx-border-radius: 8px;" +
                "-fx-border-color: #cbd5e1;" +
                "-fx-background-color: white;"
        );

        Button addButton = new Button("Add Task");
        stylePrimaryButton(addButton);
        addButton.setOnAction(e -> addTask());

        grid.add(createStyledLabel("Title:"), 0, 0);
        grid.add(titleField, 1, 0);

        grid.add(createStyledLabel("Status:"), 0, 1);
        grid.add(statusComboBox, 1, 1);

        grid.add(createStyledLabel("Added By:"), 2, 0);
        grid.add(addedByField, 3, 0);

        grid.add(createStyledLabel("Creation Date:"), 2, 1);
        grid.add(datePicker, 3, 1);

        grid.add(addButton, 4, 0);

        return grid;
    }

    private FlowPane createAnalysisButtons() {
        FlowPane box = new FlowPane();
        box.setHgap(10);
        box.setVgap(10);

        Button aliTasksButton = new Button("Titles By Ali");
        Button earliestButton = new Button("Earliest 4 Tasks");
        Button aSevenButton = new Button("Start A + 7 Letters");
        Button activeUserButton = new Button("Most Active User");
        Button statusCountButton = new Button("Open / Closed Count");
        Button samiCountButton = new Button("Count By Sami");

        styleSecondaryButton(aliTasksButton);
        styleSecondaryButton(earliestButton);
        styleSecondaryButton(aSevenButton);
        styleSecondaryButton(activeUserButton);
        styleSecondaryButton(statusCountButton);
        styleSecondaryButton(samiCountButton);

        aliTasksButton.setOnAction(e -> showTitlesByUser("Ali"));
        earliestButton.setOnAction(e -> showEarliestFourTasks());
        aSevenButton.setOnAction(e -> showTasksStartASevenLetters());
        activeUserButton.setOnAction(e -> showMostActiveContributor());
        statusCountButton.setOnAction(e -> showStatusCount());
        samiCountButton.setOnAction(e -> showCountByUser("Sami"));

        box.getChildren().addAll(
                aliTasksButton,
                earliestButton,
                aSevenButton,
                activeUserButton,
                statusCountButton,
                samiCountButton
        );

        return box;
    }

    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();

        Menu fileMenu = new Menu("File");
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setOnAction(e -> System.exit(0));
        fileMenu.getItems().add(exitItem);

        Menu appearanceMenu = new Menu("Appearance");

        MenuItem fontArial = new MenuItem("Arial Font");
        fontArial.setOnAction(e -> rootContent.setStyle("-fx-font-family: Arial; -fx-font-size: 14px;"));

        MenuItem fontVerdana = new MenuItem("Verdana Font");
        fontVerdana.setOnAction(e -> rootContent.setStyle("-fx-font-family: Verdana; -fx-font-size: 15px;"));

        MenuItem boldStyle = new MenuItem("Bold Style");
        boldStyle.setOnAction(e -> rootContent.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;"));

        MenuItem largeFont = new MenuItem("Large Font");
        largeFont.setOnAction(e -> rootContent.setStyle("-fx-font-size: 18px;"));

        appearanceMenu.getItems().addAll(fontArial, fontVerdana, boldStyle, largeFont);

        Menu helpMenu = new Menu("Help");
        MenuItem aboutItem = new MenuItem("About");
        aboutItem.setOnAction(e ->
                AlertUtil.showInfo(
                        "About",
                        "Task Management System\nJavaFX Desktop Application\nCreated for managing and analyzing tasks."
                )
        );
        helpMenu.getItems().add(aboutItem);

        menuBar.getMenus().addAll(fileMenu, appearanceMenu, helpMenu);

        return menuBar;
    }

    private void addTask() {
        try {
            String title = titleField.getText().trim();
            String status = statusComboBox.getValue();
            String addedBy = addedByField.getText().trim();
            LocalDate date = datePicker.getValue();

            if (title.isEmpty()) {
                AlertUtil.showError("Validation Error", "Title must not be empty.");
                return;
            }

            if (status == null || (!status.equalsIgnoreCase("open") && !status.equalsIgnoreCase("closed"))) {
                AlertUtil.showError("Validation Error", "Status must be open or closed.");
                return;
            }

            if (addedBy.isEmpty()) {
                AlertUtil.showError("Validation Error", "Added By must not be empty.");
                return;
            }

            if (date == null) {
                AlertUtil.showError("Validation Error", "Please select a creation date.");
                return;
            }

            int newId = generateNewId();
            Task task = new Task(newId, title, status, addedBy, date);

            taskObservableList.add(task);
            repository.saveTask(task);

            clearFields();
            updateTotalTasksLabel();

            AlertUtil.showInfo("Success", "Task added successfully.");

        } catch (IOException ex) {
            AlertUtil.showError("File Error", "Could not save task to CSV file.");
        }
    }

    private int generateNewId() {
        if (taskObservableList.isEmpty()) {
            return 1;
        }

        return taskObservableList.stream()
                .mapToInt(Task::getId)
                .max()
                .orElse(0) + 1;
    }

    private void loadTasksFromFile() {
        try {
            List<Task> tasks = repository.loadTasks();
            taskObservableList.setAll(tasks);
            updateTotalTasksLabel();
        } catch (Exception ex) {
            AlertUtil.showError("File Error", "Could not load tasks from CSV file.");
        }
    }

    private void updateTotalTasksLabel() {
        if (totalTasksLabel != null) {
            totalTasksLabel.setText("Total Tasks: " + taskObservableList.size());
        }
    }

    private void clearFields() {
        titleField.clear();
        statusComboBox.setValue(null);
        addedByField.clear();
        datePicker.setValue(null);
    }

    private void showTitlesByUser(String user) {
        List<String> titles = TaskAnalyzer.getTitlesByUserSortedById(taskObservableList, user);

        if (titles.isEmpty()) {
            AlertUtil.showInfo("Result", "No tasks found for " + user);
        } else {
            AlertUtil.showInfo("Tasks Added By " + user, String.join("\n", titles));
        }
    }

    private void showEarliestFourTasks() {
        List<Task> tasks = TaskAnalyzer.getEarliestFourTasks(taskObservableList);
        showTaskListInAlert("Earliest Four Tasks", tasks);
    }

    private void showTasksStartASevenLetters() {
        List<Task> tasks = TaskAnalyzer.getTasksStartWithAAndSevenLetters(taskObservableList);
        showTaskListInAlert("Tasks Start With A And Have 7 Letters", tasks);
    }

    private void showMostActiveContributor() {
        String result = TaskAnalyzer.getMostActiveContributor(taskObservableList);
        AlertUtil.showInfo("Most Active Contributor", result);
    }

    private void showStatusCount() {
        long openCount = TaskAnalyzer.countByStatus(taskObservableList, "open");
        long closedCount = TaskAnalyzer.countByStatus(taskObservableList, "closed");

        AlertUtil.showInfo(
                "Status Count",
                "Open Tasks: " + openCount + "\nClosed Tasks: " + closedCount
        );
    }

    private void showCountByUser(String user) {
        long count = TaskAnalyzer.countByUser(taskObservableList, user);
        AlertUtil.showInfo("Tasks Added By " + user, user + " added " + count + " tasks.");
    }

    private void showTaskListInAlert(String title, List<Task> tasks) {
        if (tasks.isEmpty()) {
            AlertUtil.showInfo(title, "No tasks found.");
            return;
        }

        StringBuilder builder = new StringBuilder();

        for (Task task : tasks) {
            builder.append(task.toString()).append("\n");
        }

        AlertUtil.showInfo(title, builder.toString());
    }

    private void styleTextField(TextField textField) {
        textField.setPrefWidth(180);
        textField.setStyle(
                "-fx-background-color: white;" +
                "-fx-border-color: #cbd5e1;" +
                "-fx-border-radius: 8px;" +
                "-fx-background-radius: 8px;" +
                "-fx-padding: 8px;" +
                "-fx-font-size: 13px;"
        );
    }

    private Label createStyledLabel(String text) {
        Label label = new Label(text);
        label.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #334155;"
        );
        return label;
    }

    private void stylePrimaryButton(Button button) {
        button.setStyle(
                "-fx-background-color: #2563eb;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 9px 18px;" +
                "-fx-background-radius: 10px;" +
                "-fx-cursor: hand;"
        );
    }

    private void styleSecondaryButton(Button button) {
        button.setStyle(
                "-fx-background-color: #f1f5f9;" +
                "-fx-text-fill: #0f172a;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 8px 14px;" +
                "-fx-background-radius: 10px;" +
                "-fx-border-radius: 10px;" +
                "-fx-border-color: #cbd5e1;" +
                "-fx-cursor: hand;"
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}